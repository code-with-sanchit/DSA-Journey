/**
 * Problem: Maximize value within capacity W when each item may be chosen unlimited times
 * Difficulty: Medium
 * Pattern: Unbounded Knapsack DP
 * Approach: Forward capacity loop lets each item be reused multiple times.
 * TC: O(N * W)
 * SC: O(W)
 */

class UnboundedKnapsack {

    static int unboundedKnapsack(int[] wt, int[] val, int cap) {
        if (wt == null || val == null || cap <= 0 || wt.length != val.length) return 0;
        int[] dp = new int[cap + 1];
        for (int i = 0; i < wt.length; i++) {
            for (int w = wt[i]; w <= cap; w++) {
                dp[w] = Math.max(dp[w], val[i] + dp[w - wt[i]]);
            }
        }
        return dp[cap];
    }

    public static void main(String[] args) {
        System.out.println(unboundedKnapsack(new int[]{2, 4, 6}, new int[]{5, 11, 13}, 10));
        System.out.println(unboundedKnapsack(new int[]{5, 10, 15}, new int[]{10, 40, 50}, 8));
    }
}
