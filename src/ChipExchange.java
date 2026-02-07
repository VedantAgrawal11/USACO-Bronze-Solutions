import java.util.Scanner;

public class ChipExchange {

    // Check if Bessie can reach fa A-chips with x additional chips in worst-case distribution
    public static boolean canReach(long a, long b, long ca, long cb, long fa, long x) {
        // In the worst case, adversary gives as few B chips as possible to maximize difficulty
        long totalB = Math.min(b + x, (x + b)); // B can't exceed b + x
        long maxExchanges = (totalB) / cb;
        long totalA = a + maxExchanges * ca;
        return totalA >= fa;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            long a = scanner.nextLong();
            long b = scanner.nextLong();
            long ca = scanner.nextLong();
            long cb = scanner.nextLong();
            long fa = scanner.nextLong();

            if (a >= fa) {
                System.out.println(0);
                continue;
            }

            long left = 0;
            long right = (long)1e18; // high enough to cover largest cases
            long answer = right;

            while (left <= right) {
                long mid = left + (right - left) / 2;
                long maxExchanges = (b + mid) / cb;
                long totalA = a + maxExchanges * ca;
                if (totalA >= fa) {
                    answer = mid;
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            System.out.println(answer);
        }

        scanner.close();
    }
}
