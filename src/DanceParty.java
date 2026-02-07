import java.util.Scanner;
public class DanceParty {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arrX = new int[n];
        int[] arrY = new int[n];
        for (int k = 0; k < n; k++) {
            arrX[k] = scanner.nextInt();
            arrY[k] = scanner.nextInt();
        }

        int maxDist = 0;
        int p1 = 0;
        int p2 = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                if ((((arrX[i] - arrX[j]) * (arrX[i] - arrX[j])) + ((arrY[i] - arrY[j]) * (arrY[i] - arrY[j]))) > maxDist) {
                    p1 = i+1;
                    p2 = j+1;
                    maxDist = (((arrX[i] - arrX[j]) * (arrX[i] - arrX[j])) + ((arrY[i] - arrY[j]) * (arrY[i] - arrY[j])));
                    System.out.println("p1: " + p1 + " p2: " + p2);

                }
            }
        }
        System.out.println(p1);
        System.out.println(p2);


    }
}
