package lab8_1;

public class prefixsum {

    int[] p;

    public prefixsum(int[] a) {
        p = new int[a.length + 1];
        for (int k = 0; k < a.length; k++) {
            p[k + 1] = p[k] + a[k];
        }
    }

    public int getsum(int from, int to) {
        return p[to + 1] - p[from];
    }
}