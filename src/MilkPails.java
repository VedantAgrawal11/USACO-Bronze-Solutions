import java.util.Scanner;
import java.io.*;

public class MilkPails {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(new File("pails.in"));
        PrintWriter out = new PrintWriter(new FileWriter("pails.out"));
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int m = scanner.nextInt();

        int a = 0;
        int b = 0;
        int max = 0;
        double maxB = Math.floor(m / y);
        while (true) {
            if (b > maxB) {
                break;
            }
            while (true) {

                if (x * a + y * b <= m) {
                    max = Math.max(max, x * a + y * b);
                } else {
                    break;
                }
                a++;
            }
            a = 0;
            b++;
        }
        out.println(max);
        out.close();
    }
}