import java.io.*;
import java.util.*;
public class MixingMilk {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(new File("mixmilk.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("mixmilk.out"));
//        Scanner scanner = new Scanner(System.in);
        int c1 =  scanner.nextInt();
        int m1 = scanner.nextInt();
        int c2 =  scanner.nextInt();
        int m2 = scanner.nextInt();
        int c3 =  scanner.nextInt();
        int m3 = scanner.nextInt();

        boolean a = true;
        boolean b = false;
        for (int i = 1; i <= 100; i++) {
            if (a) {
                a = false;
                b = true;
                if(m1 + m2 <= c2) {
                    // pour all
                    m2 += m1;
                    m1 = 0;
                } else {
                    // pour c2 - m2
                    m1 -= (c2-m2);
                    m2 = c2;
                }

            } else if (b) {
                b = false;
                if(m2 + m3 <= c3) {
                    m3 += m2;
                    m2 = 0;
                } else {
                    m2 -= (c3-m3);
                    m3 = c3;
                }

            } else {
                a = true;
                if(m3 + m1 <= c1) {
                    m1 += m3;
                    m3 = 0;
                } else {
                    m3 -= (c1-m1);
                    m1 = c1;
                }
            }

        }
//        System.out.println(m1);
//        System.out.println(m2);
//        System.out.println(m3);
        pw.println(m1);
        pw.println(m2);
        pw.println(m3);
        pw.close();
        scanner.close();

    }
}
