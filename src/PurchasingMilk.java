import java.io.*;
import java.util.*;

public class PurchasingMilk {

    static class Deal {
        long s;
        long c;
        Deal(long size, long cost) {
            this.s = size;
            this.c = cost;
        }
    }
    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream is) {
            in = is;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        long nextLong() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) return Long.MIN_VALUE;
            } while (c <= ' ');

            long sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }

            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val * sign;
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);

        int N = fs.nextInt();
        int Q = fs.nextInt();
        int K = Math.min(N, 31);
        long[] raw = new long[K];
        for (int i = 0; i < N; i++) {
            long v = fs.nextLong();
            if (i < K) raw[i] = v;
        }
        long[] cost = new long[K];
        cost[0] = raw[0];
        for (int i = 1; i < K; i++) {
            cost[i] = Math.min(raw[i], 2L * cost[i - 1]);
        }
        ArrayList<Deal> deals = new ArrayList<>();
        deals.add(new Deal(1L, cost[0]));
        for (int i = 1; i < K; i++) {
            if (cost[i] == 2L * cost[i - 1]) {
                continue;
            }
            deals.add(new Deal(1L << i, cost[i]));
        }
        StringBuilder out = new StringBuilder();
        for (int qi = 0; qi < Q; qi++) {
            long x = fs.nextLong();

            long remaining = x;
            long currCost = 0;
            long best = Long.MAX_VALUE / 4;
            for (int i = deals.size() - 1; i >= 0; i--) {
                Deal d = deals.get(i);

                long take = remaining / d.s;
                if (take > 0) {
                    currCost += take * d.c;
                    remaining -= take * d.s;
                }
                if (remaining > 0) {
                    best = Math.min(best, currCost + d.c);
                } else {
                    best = Math.min(best, currCost);
                }
            }
            out.append(best).append('\n');
        }
        System.out.print(out.toString());
    }
}