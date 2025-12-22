import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class javaCoreTest {
    private static final List<String> list = new ArrayList<>(Arrays.asList(
        "Java", 
        "JavaCore", 
        "List", 
        "ArrayList",
        "tran.the.dung@vsi-international.com", 
        "dungtt@gmail.com", 
        "d@ung@vsi-international.com",
        "VietSoftw@re@vsi-international.com", 
        "@@@gmail.com"
    ));

    private static final char at = new Character('@');
    private static final char dot = new Character('.');

    private static void execute() {
        List<String> exeList = new ArrayList<>();
        StringBuffer buffer = new StringBuffer();
        boolean check = true;

        for (String string : list) {
            check = true;
            buffer = new StringBuffer("");
            for (int i = string.length() - 1; i >= 0; i--) {
                if (string.charAt(i) == at) {
                    if (check) {
                        buffer.append(at); 
                        check = false;
                    }
                    else continue;
                }
                else if (check) {
                    buffer.append(dot);
                }
                else {
                    buffer.append(string.charAt(i));
                }
            }
            if (!check) exeList.add(buffer.toString());
        }

        for (String s : exeList) {
            for (int i = s.length() - 1; i >= 0; i--) {
                System.out.print(s.charAt(i));
            }
            System.out.print('\n');
        }
    }

    public static void main(String[] args) {
        try {
            execute();
        }
        catch (Exception e) {
            System.err.print(e);
        }
    }
}