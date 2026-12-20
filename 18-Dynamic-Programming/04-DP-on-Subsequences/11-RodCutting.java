/**
 * Problem: Maximize profit cutting a rod of length N given price[i] for piece length i + 1
 * Difficulty: Medium
 * Pattern: Unbounded Knapsack Reduction
 * Approach: Treat piece length (i + 1) as weight and price[i] as value in unbounded knapsack.
 * TC: O(N^2)
 * SC: O(N)
 */

class RodCutting {

    static int cutRod(int[] price) {
        if (price == null || price.length == 0) return 0;
        int n = price.length;
        int[] dp = new int[n + 1];
        for (int len = 1; len <= n; len++) {
            int p = price[len - 1];
            for (int total = len; total <= n; total++) {
                dp[total] = Math.max(dp[total], p + dp[total - len]);
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(cutRod(new int[]{2, 5, 7, 8, 10}));
        System.out.println(cutRod(new int[]{3, 5, 8, 9, 10, 17, 17, 20}));
    }
}
