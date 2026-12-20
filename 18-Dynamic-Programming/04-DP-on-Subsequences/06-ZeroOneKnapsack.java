/**
 * Problem: Maximize total value within weight capacity W using each item at most once
 * Difficulty: Medium
 * Pattern: 0/1 Knapsack DP
 * Approach: Update 1D dp array from capacity W down to wt[i] to prevent reusing the same item.
 * TC: O(N * W)
 * SC: O(W)
 */

class ZeroOneKnapsack {

    static int knapsack(int[] wt, int[] val, int cap) {
        if (wt == null || val == null || cap <= 0 || wt.length != val.length) return 0;
        int[] dp = new int[cap + 1];
        for (int i = 0; i < wt.length; i++) {
            for (int w = cap; w >= wt[i]; w--) {
                dp[w] = Math.max(dp[w], val[i] + dp[w - wt[i]]);
            }
        }
        return dp[cap];
    }

    public static void main(String[] args) {
        System.out.println(knapsack(new int[]{3, 2, 5}, new int[]{30, 40, 60}, 6));
        System.out.println(knapsack(new int[]{1, 2, 4, 5}, new int[]{5, 4, 8, 6}, 5));
    }
}
