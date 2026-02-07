import java.io.*;

public class MooHunt {

    private static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = readByte();
                if (c == -1) return Integer.MIN_VALUE;
            } while (c <= ' ');

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int k = fs.nextInt();

        int fullMask = (1 << n) - 1;
        int mSize = 1 << n;
        int[] w = new int[mSize * n];

        for (int i = 0; i < k; i++) {
            int x = fs.nextInt() - 1;
            int y = fs.nextInt() - 1;
            int z = fs.nextInt() - 1;
            int needOmask = (1 << y) | (1 << z);
            w[needOmask * n + x] += 1;
        }

        int[] needList = new int[mSize];
        int needCount = 0;
        boolean[] usedNeed = new boolean[mSize];
        for (int need = 0; need < mSize; need++) {
            int baseIdx = need * n;
            boolean any = false;
            for (int x = 0; x < n; x++) {
                if (w[baseIdx + x] != 0) {
                    any = true;
                    break;
                }
            }
            if (any) {
                usedNeed[need] = true;
                needList[needCount++] = need;
            }
        }
        int[] score = new int[mSize];
        int[] f = new int[mSize];
        for (int i = 0; i < needCount; i++) {
            int need = needList[i];
            int baseIdx = need * n;

            f[0] = 0;
            for (int mask = 1; mask < mSize; mask++) {
                int lsb = mask & -mask;
                int bit = Integer.numberOfTrailingZeros(lsb);
                f[mask] = f[mask ^ lsb] + w[baseIdx + bit];
            }

            int allowed = fullMask ^ need;
            for (int mask = allowed; ; mask = (mask - 1) & allowed) {
                score[mask] += f[mask];
                if (mask == 0) break;
            }
        }
        int maxScore = -1;
        int boardCount = 0;
        for (int mask = 0; mask < mSize; mask++) {
            int s = score[mask];
            if (s > maxScore) {
                maxScore = s;
                boardCount = 1;
            } else if (s == maxScore) {
                boardCount++;
            }
        }
        System.out.println(maxScore + " " + boardCount);
    }
}