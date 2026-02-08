import java.util.Scanner;
public class WorkingTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int q = scanner.nextInt();

        int[] mins = new int[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            mins[i] = scanner.nextInt();
            max += mins[i];
        }
        int[] arr = new int[max];
        int x = 0;
        int count = 0;
        while (true) {
            if (x >= n) {
                break;
            }
            int a = mins[x];
            for (int j = 0; j < a; j++) {
                arr[count] = x + 1;
                count++;
            }
            x++;
        }
        for (int i = 0; i < q; i++) {
            int a = scanner.nextInt();
            System.out.println(arr[a]);
        }
    }
}