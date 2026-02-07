import java.util.Scanner;
public class Photoshoot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int q =  scanner.nextInt();
        int [][] arr = new int[n][n];
        int [] r = new int[q];
        int [] c = new int[q];
        int [] v = new int[q];
        for(int i = 0; i < q; i++){
            r[i] = scanner.nextInt();
            c[i] = scanner.nextInt();
            v[i] = scanner.nextInt();
        }

        for(int x = 0; x < q; x++) {
            arr[r[x]-1][c[x]-1] = v[x];
            int maxSum = 0;
            for(int y = 0; y <= n-k; y++) {
                for(int l = 0; l <= q-k; l++) {
                    int sum = 0;
                    for(int i = y; i <= k; i++) {
                        for(int j = l; j <= k; j++){
                            sum += arr[i][j];
                        }
                    }
                    maxSum = Math.max(maxSum, sum);
                }
            }

            System.out.println(maxSum);
        }
    }
}
