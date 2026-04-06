import java.util.Scanner;
public class SystemInstallation {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int max = 0;
        int r = 0;
        int c = 0;
        int curRow = 0;
        int curCol = 0;
        int [][] arr = new int [n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                arr[i][j] = scanner.nextInt();
            }
        }
        for(int i = 0; i <= n-3; i++) { // nr
            for(int j = 0; j <= m-3; j++) { // nc
                int cur = 0;
                curRow = i;
                curCol = j;
                cur += arr[i][j];
                cur+= arr[i][j+1];
                cur += arr[i][j+2];
                cur += arr[i+1][j];
                cur+= arr[i+1][j+1];
                cur += arr[i+1][j+2];
                cur += arr[i+2][j];
                cur+= arr[i+2][j+1];
                cur += arr[i+2][j+2];
                if(cur > max) {
                    max = cur;
                    r = curRow;
                    c = curCol;
                }
            }
        }
        System.out.println(max);
        System.out.print(r+1+ " ");
        System.out.println(c+1);
    }
}
