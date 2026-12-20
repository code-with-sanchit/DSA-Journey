/**
 * Problem: Count subsets of non-negative integers summing to K modulo 1e9 + 7
 * Difficulty: Medium
 * Pattern: 0/1 Knapsack Counting DP
 * Approach: Backward update dp[t] = (dp[t] + dp[t - num]) % MOD handles zeros cleanly.
 * TC: O(N * K)
 * SC: O(K)
 */

class CountSubsetsWithSumK {

    static int countSubsets(int[] arr, int k) {
        if (arr == null || k < 0) return 0;
        int MOD = 1_000_000_007;
        int[] dp = new int[k + 1];
        dp[0] = 1;
        for (int num : arr) {
            for (int t = k; t >= num; t--) {
                dp[t] = (dp[t] + dp[t - num]) % MOD;
            }
        }
        return dp[k];
    }

    public static void main(String[] args) {
        System.out.println(countSubsets(new int[]{1, 2, 2, 3}, 3));
        System.out.println(countSubsets(new int[]{0, 0, 1}, 1));
    }
}
