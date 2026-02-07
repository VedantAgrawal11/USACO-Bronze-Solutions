import java.util.Scanner;
public class ThreeCardMonte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [][] arr = new int[n][3];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < 3; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }
        int max = 0;
        for(int j = 1; j <= 3; j++) {
            int pos = j;
            int curMax = 0;
            for(int i = 0; i < n; i++) {
                if (arr[i][0] == pos) {
                    pos = arr[i][1];
                } else if(arr[i][1] == pos) {
                    pos = arr[i][0];
                }
                if(arr[i][2] == pos) {
                    curMax++;
                }
            }
            max = Math.max(max, curMax);
        }
        System.out.println(max);
    }
}
