import java.util.Scanner;
public class StoneSwapping {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [][] orgArr = new int[n][n];
        int [][] copyArr = new int[n][n];
        for(int i = 0; i < n; i++) {
            String s = scanner.next();
            for(int j = 0; j < n; j++) {
                if(s.charAt(j) == '@') {
                    orgArr[i][j] = 1;
                } else {
                    orgArr[i][j] = 0;
                }
            }
        }
        for(int i = 0; i < n; i++) {
            String s = scanner.next();
            for(int j = 0; j < n; j++) {
                if(s.charAt(j) == '@') {
                    copyArr[i][j] = 1;
                } else {
                    copyArr[i][j] = 0;
                }
            }
        }
        if(check(rotate(orgArr, n),copyArr, n)) {
            System.out.println(1);
        } else if(check(rotate(rotate(orgArr,n), n), copyArr, n)) {
            System.out.println(2);
        } else if(check(rotate(rotate(rotate(orgArr, n), n), n), copyArr, n)) {
            System.out.println(3);
        } else if(check(reflect(orgArr, n), copyArr, n)) {
            System.out.println(4);
        } else if(check(reflect(rotate(orgArr, n), n), copyArr, n) || check(reflect(rotate(rotate(orgArr,n), n), n), copyArr, n) || check(reflect(rotate(rotate(rotate(orgArr, n), n), n), n), copyArr, n)) {
            System.out.println(5);
        } else if(check(orgArr, copyArr, n)) {
            System.out.println(6);
        } else {
            System.out.println(7);
        }

    }
    public static boolean check(int [][] org, int [][] copy, int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(org[i][j] != copy[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    public static int [][] rotate(int [][] arr, int n) {
        int [][] newArr = new int[n][n];
        int a = 0;
        int b = 0;
        for(int i = 0; i < n; i++) {
            for(int j = n-1; j >= 0; j--) {
                if(a >= n) {
                    a = 0;
                }
                if(b >= n) {
                    b = 0;
                }
                newArr[a][b] = arr[j][i];
                b++;
            }
            a++;
        }
        return newArr;
    }
    public static int[][] reflect(int [][] arr, int n) {
        int [][] newArr = new int[n][n];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                newArr[i][j] = arr[i][n-1-j];
            }
        }
        return newArr;
    }
}