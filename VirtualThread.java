import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.CountDownLatch;

public class VirtualThread {
    private static final int THREAD_COUNT = 10000;
    private static final String TEST_URL = "https://postman-echo.com/delay/1"; // Delay 1s

    public static void main(String[] args) throws InterruptedException {
        // System.out.println("--- Platform Threads Demo ---");
        // runWithThreads(false);

        System.out.println("\\n--- Virtual Threads Demo ---");
        runWithThreads(true);
    }

    private static void runWithThreads(boolean useVirtualThread) throws InterruptedException{
        Thread[] threads = new Thread[THREAD_COUNT];
        CountDownLatch readyLatch = new CountDownLatch(THREAD_COUNT);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch doneLatch = new CountDownLatch(THREAD_COUNT);

        Runnable task = () -> {
            try {
                readyLatch.countDown();
                startLatch.await();

                performHttpRequest();
            }
            catch(Exception e) {
                Thread.currentThread().interrupt();
            } finally {
                doneLatch.countDown();
            }
        };

        for (int i = 0; i < THREAD_COUNT; i++) {
            threads[i] = useVirtualThread
                    ? Thread.ofVirtual().unstarted(task)
                    : new Thread(task);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        readyLatch.await(); // Chờ đến khi tất cả thread đều đã sẵn sàng
        long start = System.currentTimeMillis();
        startLatch.countDown(); // Bắt đầu đồng loạt
        doneLatch.await(); // Chờ đến khi tất cả task hoàn thành
        long end = System.currentTimeMillis();

        System.out.println((useVirtualThread ? "Virtual" : "Platform") +
                " threads total time: " + (end - start) + " ms");
    }

    private static void performHttpRequest() {
        try {
            URL url = new URL(TEST_URL);
            HttpURLConnection conn = (HttpURLConnection)url.openConnection();
            conn.setRequestMethod("GET");

            try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                while (in.readLine() != null) {
                    
                }
            }
        }
        catch(Exception e) {
            System.err.println("Request failed: " + e.getMessage());
        }
    }
}
