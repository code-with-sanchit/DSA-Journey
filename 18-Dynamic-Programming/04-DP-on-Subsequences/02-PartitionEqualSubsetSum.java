/**
 * Problem: Check if an array can be partitioned into two subsets with equal sum
 * Difficulty: Medium
 * Pattern: Subset Sum Reduction
 * Approach: Return false if total sum is odd; otherwise run subset sum DP for target = total / 2.
 * TC: O(N * sum/2)
 * SC: O(sum/2)
 */

class PartitionEqualSubsetSum {

    static boolean canPartition(int[] nums) {
        if (nums == null || nums.length == 0) return false;
        int sum = 0;
        for (int n : nums) sum += n;
        if ((sum & 1) == 1) return false;
        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int n : nums) {
            for (int t = target; t >= n; t--) {
                if (dp[t - n]) dp[t] = true;
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{1, 5, 11, 5}));
        System.out.println(canPartition(new int[]{1, 2, 3, 5}));
    }
}
