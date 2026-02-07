import java.util.Scanner;
import java.util.Arrays;
public class Hills {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int min = 100*100;
        int cur = 100*100;
        for (int i = 0; i < 83; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[j] < i) {
                    cur += (i -  arr[j]) * (i -  arr[j]);
                } else if (arr[j] > i+17) {
                    cur += (arr[j] - (i+17)) * (arr[j] - (i+17));
                }
            }
            System.out.println("cur: " + cur);
            min = Math.min(min, cur);
            cur = 0;

        }
        System.out.println(min);
    }
}
