import java.util.Scanner;

public class Forked {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for (int i = 0; i < t; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int kx = scanner.nextInt();
            int ky = scanner.nextInt();
            int qx = scanner.nextInt();
            int qy = scanner.nextInt();
            int poss = 0;
            int diffx = Math.abs(kx - qx);
            int diffy = Math.abs(ky - qy);
            if (diffx == 0) {
                if (a == b && 2 * a == diffy) {
                    poss = 2;
                } else {
                    poss = 0;
                }
            } else if (diffy == 0) {
                if (a == b && 2 * a == diffx) {
                    poss = 2;
                } else {
                    poss = 0;
                }
            } else if ((2 * a == diffx && 2 * b == diffy) || (2 * b == diffx && 2 * a == diffy)) {
                poss = 1;
            } else if (a + b == diffx && a + b == diffy) {
                poss = 2;
            } else {
                poss = 0;
            }
            System.out.println(poss);

        }
        scanner.close();

    }


}
