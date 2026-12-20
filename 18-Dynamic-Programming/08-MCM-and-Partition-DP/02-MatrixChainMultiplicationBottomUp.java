/**
 * Problem: Minimum scalar multiplications using bottom-up tabular MCM DP
 * Difficulty: Hard
 * Pattern: Partition DP (Tabulation)
 * Approach: Fill table by increasing chain length from 2 to n - 1 evaluating all split points k.
 * TC: O(N^3)
 * SC: O(N^2)
 */

class MatrixChainMultiplicationBottomUp {

    static int mcmTabulation(int[] arr) {
        if (arr == null || arr.length < 3) return 0;
        int n = arr.length;
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 1; i--) {
            for (int j = i + 1; j < n; j++) {
                int best = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = arr[i - 1] * arr[k] * arr[j] + dp[i][k] + dp[k + 1][j];
                    best = Math.min(best, cost);
                }
                dp[i][j] = best;
            }
        }
        return dp[1][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(mcmTabulation(new int[]{10, 20, 30, 40, 50}));
        System.out.println(mcmTabulation(new int[]{10, 30, 5, 60}));
    }
}
