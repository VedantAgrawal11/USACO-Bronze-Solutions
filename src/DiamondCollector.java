import java.util.Scanner;
import java.util.Arrays;
public class DiamondCollector {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        Arrays.sort(arr);
        int curCount = 0;
        int maxCount = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (arr[j] - arr[i] <= k) {
                    curCount++;
                } else {
                    break;
                }
            }
            maxCount = Math.max(maxCount, curCount);
            curCount = 0;
        }
        System.out.println(maxCount);

    }
}