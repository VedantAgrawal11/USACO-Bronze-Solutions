import java.util.Scanner;
public class Triangles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [][] arr = new int [n][2];
        // Receive Input
        for (int i = 0; i < n; i++) {
            for(int j = 0; j < 2; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }


        int max = 0; // area of max triangle
        for (int i = 0; i < n; i++) {
            for ( int j = 0; j < n; j++) {
                int dx = 0;
                int dy = 0;
                int cur = 0; // area of current triangle


            }
        }
    }
}
