/**
 * Problem: Determine if any subset sums exactly to target K
 * Difficulty: Medium
 * Pattern: 0/1 Knapsack Boolean DP
 * Approach: Iterate target backward in 1D boolean array so each item is used at most once.
 * TC: O(N * K)
 * SC: O(K)
 */

class SubsetSumEqualToTarget {

    static boolean isSubsetSum(int[] arr, int target) {
        if (target < 0) return false;
        if (target == 0) return true;
        if (arr == null || arr.length == 0) return false;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : arr) {
            for (int t = target; t >= num; t--) {
                if (dp[t - num]) dp[t] = true;
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(isSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9));
        System.out.println(isSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 30));
    }
}
