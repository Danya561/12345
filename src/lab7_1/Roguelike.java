package lab7_1;

import java.util.List;

public class Roguelike {
    private final long[][] sums;

    public Roguelike(List<List<Long>> coins) {
        int n = coins.size();
        int m = coins.get(0).size();
        sums = new long[n][m];

        sums[0][0] = coins.get(0).get(0);
        for (int i = 1; i < n; i++) {
            sums[i][0] = sums[i - 1][0] + coins.get(i).get(0);
        }
        for (int j = 1; j < m; j++) {
            sums[0][j] = sums[0][j - 1] + coins.get(0).get(j);
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                sums[i][j] = Math.max(sums[i - 1][j], sums[i][j - 1]) + coins.get(i).get(j);
            }
        }
    }

    public long getMaxCoins() {
        return sums[sums.length - 1][sums[0].length - 1];
    }

    public String getPath() {
        int i = sums.length - 1;
        int j = sums[0].length - 1;
        StringBuilder path = new StringBuilder();

        while (i > 0 || j > 0) {
            if (j == 0 || (i > 0 && sums[i - 1][j] >= sums[i][j - 1])) {
                path.append('D');
                i--;
            } else {
                path.append('R');
                j--;
            }
        }

        return path.reverse().toString();
    }
}