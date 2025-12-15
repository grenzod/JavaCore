import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class javaCoreTest {
    private static List<String> list = new ArrayList<>(Arrays.asList(
        "Java", "JavaCore", "List", "ArrayList",
        "tran.the.dung@vsi-international.com", "dungtt@gmail.com", "d@ung@vsi-international.com",
        "VietSoftw@re@vsi-international.com", "@@@gmail.com"
    ));

    private static void execute() {
        List<String> exeList = new ArrayList<>();
        StringBuffer buffer = new StringBuffer();
        boolean check;

        for (String string : list) {
            if (string.contains("@")) {
                check = true;
                buffer = new StringBuffer("");
                for (int i = string.length() - 1; i >= 0; i--) {
                    char c = string.charAt(i);
                    if (c == '@') {
                        if(check){
                            buffer.append('@'); 
                            check = false;
                        }
                        else continue;
                    } 
                    else if (check){
                        buffer.append('.');   
                    }
                    else buffer.append(c);
                }

                exeList.add(buffer.toString());
            }
        }

        for (String s : exeList) {
            for (int i = s.length() - 1; i >= 0; i--) {
                System.out.print(s.charAt(i));
            }
            System.out.print('\n');
        }
    }

    public static void main(String[] args) {
        execute();
    }
}