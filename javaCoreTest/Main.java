package javaCoreTest;

import java.util.List;

public class Main {
    private static final List<String> list = Data.list;
    
    public static void main(String[] args) {
        try {
            Execute.execute(list);
        }
        catch (Exception e) {
            System.err.print(e);
        }
    }
}
