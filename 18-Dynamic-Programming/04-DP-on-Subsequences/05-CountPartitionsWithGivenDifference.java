/**
 * Problem: Count ways to partition array into S1 and S2 with sum(S1) - sum(S2) = D (S1 >= S2)
 * Difficulty: Medium
 * Pattern: Subset Sum Counting Reduction
 * Approach: Reduces to counting subsets summing to (total - D) / 2 when non-negative and even.
 * TC: O(N * target)
 * SC: O(target)
 */

class CountPartitionsWithGivenDifference {

    static int countPartitions(int[] arr, int diff) {
        if (arr == null || arr.length == 0) return 0;
        int total = 0;
        for (int n : arr) total += n;
        if (total < diff || ((total - diff) & 1) == 1) return 0;
        int target = (total - diff) / 2;
        int MOD = 1_000_000_007;
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int num : arr) {
            for (int t = target; t >= num; t--) {
                dp[t] = (dp[t] + dp[t - num]) % MOD;
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(countPartitions(new int[]{5, 2, 6, 4}, 3));
        System.out.println(countPartitions(new int[]{1, 1, 1, 1}, 0));
    }
}
