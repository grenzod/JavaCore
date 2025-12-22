package javaCoreTest;

import static javaCoreTest.Constant.*;

import java.util.ArrayList;
import java.util.List;

public class Execute {
    private static final List<String> exeList = new ArrayList<>();

    public static void execute(List<String> list) {
        if (list == null) throw new RuntimeException("List is null");
        exeList.clear();

        for (String email : list) {
            int atIndex = email.lastIndexOf(AT);
            if (atIndex == -1) continue; 
            
            String local = email.substring(0, atIndex);
            
            exeList.add(local + AT + DOT);
        }

        exeList.forEach(System.out::println);
    }
}

// NoSQL
// FTP
// mỗi phân vùng dữ liệucó mặc định 3 bản sao, gần giống kafka