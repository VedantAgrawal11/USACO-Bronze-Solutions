import java.util.Scanner;
public class CoinFlipping {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        char [][] arr = new char[n][n];
        for(int i = 0; i < n; i++) {
            String s =  scanner.next();
            for(int j = 0; j < n; j++) {
                arr[i][j] = s.charAt(j);
            }
        }
        int count = 0;
        while (true) {
            if(check(n, arr)) {
                break;
            }
            int [] ret = maxDist(n, arr);
            for(int i = 0; i <= ret[0]; i++) {
                for(int j = 0; j <= ret[1]; j++) {
                    if(arr[i][j] == '1') {
                        arr[i][j] = '0';
                    } else {
                        arr[i][j] = '1';
                    }
                }
            }
            count++;
        }
        System.out.println(count);
    }
    public static boolean check(int n, char [][] arr) { // 100 operations
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(arr[i][j] == '1') {
                    return false;
                }
            }
        }
        return true;
    }
    public static int[] maxDist(int n, char [][] arr) {
        int max = 0;
        int [] ret = new int [2];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                int cur = j*j + i*i;
                if(arr[i][j] == '1') {
                    if(cur > max) {
                        max = cur;
                        ret[0] = i;
                        ret[1] = j;
                    }
                }
            }
        }
        return ret;
    }
}