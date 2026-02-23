import java.util.Scanner;
public class misinformation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int t = scanner.nextInt();
        String s = scanner.next();

        int[] time = new int[t];
        int[] a = new int[t];
        int[] b = new int[t];

        for (int i = 0; i < t; i++) {
            time[i] = scanner.nextInt();
            a[i] = scanner.nextInt() - 1;
            b[i] = scanner.nextInt() - 1;
        }

        for (int i = 0; i < t; i++) {
            for (int j = i + 1; j < t; j++) {
                if (time[j] < time[i]) {
                    int temp = time[i];
                    time[i] = time[j];
                    time[j] = temp;

                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;

                    temp = b[i];
                    b[i] = b[j];
                    b[j] = temp;
                }
            }
        }

        boolean[] possible = new boolean[n];
        int min = 251;
        int max = -1;

        for (int k = 0; k <= 251; k++) {
            boolean bool = false;
            for (int j = 0; j < n; j++) {
                if (simulate(n, t, j, k, s, a, b)) {
                    possible[j] = true;
                    bool = true;
                }
            }

            if (bool) {
                if (k < min) {
                    min = k;
                }
                if (k > max) {
                    max = k;
                }
            }
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (possible[i]) count++;
        }
        System.out.print(count + " " + min + " ");
        if (max >= 251) {
            System.out.println("Infinity");
        } else {
            System.out.println(max);
        }
    }

    public static boolean simulate(int n, int t, int start, int k, String s, int[] a, int[] b) {
        boolean[] infected = new boolean[n];
        int[] spread = new int[n];
        infected[start] = true;

        for (int i = 0; i < t; i++) {
            int x = a[i];
            int y = b[i];

            boolean xInfected = infected[x];
            boolean yInfected = infected[y];

            if (xInfected) {
                if (spread[x] < k) {
                    if (!infected[y]) {
                        infected[y] = true;
                    }
                    spread[x]++;
                }
            }

            if (yInfected) {
                if (spread[y] < k) {
                    if (!infected[x]) {
                        infected[x] = true;
                    }
                    spread[y]++;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            boolean is_actually_infected = (s.charAt(i) == '1');
            if (infected[i] != is_actually_infected) {
                return false;
            }
        }
        return true;
    }
}