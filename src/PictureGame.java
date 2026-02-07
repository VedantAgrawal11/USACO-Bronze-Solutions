import java.util.Scanner;
public class PictureGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] arr = new int [26];
        String [][] input = new String[n][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                input[i][j] = scanner.next();
            }
        }
        int cur = 0;
        int max = 0;
        int total = 0;
        for(int x = 97; x <= 122; x++) {
            char a = (char) x;
            for(int i = 0; i < n; i++) {
                for(int j = 0; j < 2; j++) {
                    cur = 0;
                    for(int k = 0; k < input[i][j].length(); k++) {
                        if (input[i][j].charAt(k) == a) {
                            cur++;
                        }
                    }
                    max = Math.max(max, cur);
                }
                total += max;
                max = 0;
            }
            arr[x-97] = total;
            total = 0;
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
