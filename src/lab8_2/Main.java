package lab8_2;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        FastScanner in = new FastScanner(System.in);
        BufferedWriter out = new BufferedWriter(
                new OutputStreamWriter(System.out));

        int n = in.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        SegmentTree st = new SegmentTree(a);

        int k = in.nextInt();

        for (int q = 0; q < k; q++) {
            int i = in.nextInt();
            int j = in.nextInt();

            out.write(String.valueOf(st.query(i, j)));
            out.newLine();
        }

        out.flush();
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;

                if (len <= 0) {
                    return -1;
                }
            }

            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int sign = 1;

            if (c == '-') {
                sign = -1;
                c = read();
            }

            int value = 0;

            while (c >= '0' && c <= '9') {
                value = value * 10 + (c - '0');
                c = read();
            }

            return value * sign;
        }
    }
}