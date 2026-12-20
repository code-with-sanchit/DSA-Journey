/**
 * Problem: Minimum total cost to cut a stick of length N at given cut positions
 * Difficulty: Hard
 * Pattern: Partition DP on Sorted Cuts
 * Approach: Pad cuts with 0 and N, sort, then try every first cut k in [i..j] adding cost c[j+1] - c[i-1].
 * TC: O(M^3) where M is cuts length
 * SC: O(M^2)
 */

import java.util.Arrays;

class MinimumCostToCutStick {

    static int minCost(int n, int[] cuts) {
        if (cuts == null || cuts.length == 0) return 0;
        int m = cuts.length;
        int[] c = new int[m + 2];
        c[0] = 0;
        c[m + 1] = n;
        System.arraycopy(cuts, 0, c, 1, m);
        Arrays.sort(c);
        int[][] dp = new int[m + 2][m + 2];
        for (int i = m; i >= 1; i--) {
            for (int j = i; j <= m; j++) {
                int best = Integer.MAX_VALUE;
                for (int k = i; k <= j; k++) {
                    int cost = (c[j + 1] - c[i - 1]) + dp[i][k - 1] + dp[k + 1][j];
                    best = Math.min(best, cost);
                }
                dp[i][j] = best;
            }
        }
        return dp[1][m];
    }

    public static void main(String[] args) {
        System.out.println(minCost(7, new int[]{1, 3, 4, 5}));
        System.out.println(minCost(9, new int[]{5, 6, 1, 4, 2}));
    }
}
