import java.util.Scanner;
public class CrystalBalls {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for (int x = 0; x < t; x++) {
            int[] a = new int[4];
            int[] b = new int[4];

            int aWins = 0;
            int bWins = 0;

            for (int k = 0; k < 4; k++) {
                a[k] = scanner.nextInt();
            }

            for (int k = 0; k < 4; k++) {
                b[k] = scanner.nextInt();
            }

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (a[i] > b[j]) {
                        aWins++;
                    }
                    if (a[i] < b[j]) {
                        bWins++;
                    }
                    System.out.println("aWins: " + aWins + "  bWins: " + bWins);
                }
            }

            if (aWins == bWins) {
                System.out.println("no");
            } else {
                System.out.println("yes");
            }
        }
    }
}
