package lab7_2;

public class LisSolver {


    public static int[] findLis(int[] a) {
        int n = a.length;
        if (n == 0) {
            return new int[0];
        }

        int[] dp = new int[n];
        int[] prev = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            prev[i] = -1;
            for (int j = 0; j < i; j++) {
                if (a[j] < a[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
        }

        int bestEnd = 0;
        for (int i = 1; i < n; i++) {
            if (dp[i] > dp[bestEnd]) {
                bestEnd = i;
            }
        }

        int k = dp[bestEnd];
        int[] result = new int[k];
        int cur = bestEnd;
        for (int pos = k - 1; pos >= 0; pos--) {
            result[pos] = a[cur];
            cur = prev[cur];
        }
        return result;
    }
}
