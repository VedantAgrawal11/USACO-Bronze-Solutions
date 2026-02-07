import java.io.*;
import java.util.Scanner;

public class TheCowSignal {
    public static void main(String[] args) throws  IOException {
        Scanner scanner = new Scanner(new File("cowsignal.in"));
        PrintWriter pw = new PrintWriter( new FileWriter("cowsignal.out"));
        int m =  scanner.nextInt();
        int n = scanner.nextInt();
        int k  = scanner.nextInt();
        char [][] arr = new char [m][n];
        for(int i = 0; i < m; i++) {
            String a = scanner.next();
            for(int j = 0; j < n; j++) {
                arr[i][j] = a.charAt(j);
            }
        }
        for (int i = 0; i < m; i++) {
            String s = "";
            for(int j = 0; j < n; j++) {
                for(int l = 0; l <k; l++) {
                    s += arr[i][j];
                }
            }
            for(int j = 0; j < k; j++) {
                pw.println(s);
            }
//            System.out.println(s);
        }
        pw.close();
        scanner.close();
    }
}
