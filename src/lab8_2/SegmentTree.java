package lab8_2;
public class SegmentTree {
    private final int n;
    private final int[] tree;

    public SegmentTree(int[] a) {
        n = a.length;
        tree = new int[4 * n];
        build(1, 0, n, a);
    }

    private void build(int node, int l, int r, int[] a) {
        if (r - l == 1) {
            tree[node] = a[l];
            return;
        }

        int mid = (l + r) / 2;

        build(node * 2, l, mid, a);
        build(node * 2 + 1, mid, r, a);

        tree[node] = Math.min(tree[node * 2],
                tree[node * 2 + 1]);
    }

    public int query(int i, int j) {
        return query(1, 0, n, i, j);
    }

    private int query(int node, int l, int r, int i, int j) {
        if (j <= l || r <= i) {
            return Integer.MAX_VALUE;
        }

        if (i <= l && r <= j) {
            return tree[node];
        }

        int mid = (l + r) / 2;

        int leftMin = query(node * 2, l, mid, i, j);
        int rightMin = query(node * 2 + 1, mid, r, i, j);

        return Math.min(leftMin, rightMin);
    }
}