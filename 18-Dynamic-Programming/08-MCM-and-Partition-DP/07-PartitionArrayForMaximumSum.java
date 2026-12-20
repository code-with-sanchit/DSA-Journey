/**
 * Problem: Partition array into contiguous chunks of length <= K replacing each chunk with its max to maximize sum
 * Difficulty: Medium
 * Pattern: Front Partition 1D DP
 * Approach: For each start i try chunk sizes 1..K tracking running max and updating dp[i].
 * TC: O(N * K)
 * SC: O(N)
 */

class PartitionArrayForMaximumSum {

    static int maxSumAfterPartitioning(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0) return 0;
        int n = arr.length;
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int maxVal = 0, best = 0;
            for (int len = 1; len <= k && i + len - 1 < n; len++) {
                maxVal = Math.max(maxVal, arr[i + len - 1]);
                best = Math.max(best, len * maxVal + dp[i + len]);
            }
            dp[i] = best;
        }
        return dp[0];
    }

    public static void main(String[] args) {
        System.out.println(maxSumAfterPartitioning(new int[]{1, 15, 7, 9, 2, 5, 10}, 3));
        System.out.println(maxSumAfterPartitioning(new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3}, 4));
    }
}
