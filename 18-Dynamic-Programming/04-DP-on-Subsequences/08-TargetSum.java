/**
 * Problem: Count ways to assign '+' or '-' before each array element so total equals target
 * Difficulty: Medium
 * Pattern: Subset Sum Counting Reduction
 * Approach: Reduces to counting subsets summing to (total + target) / 2 when valid and even.
 * TC: O(N * subsetTarget)
 * SC: O(subsetTarget)
 */

class TargetSum {

    static int findTargetSumWays(int[] nums, int target) {
        if (nums == null || nums.length == 0) return 0;
        int total = 0;
        for (int n : nums) total += n;
        if (Math.abs(target) > total || ((total + target) & 1) == 1) return 0;
        int sub = (total + target) / 2;
        int[] dp = new int[sub + 1];
        dp[0] = 1;
        for (int n : nums) {
            for (int t = sub; t >= n; t--) {
                dp[t] += dp[t - n];
            }
        }
        return dp[sub];
    }

    public static void main(String[] args) {
        System.out.println(findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3));
        System.out.println(findTargetSumWays(new int[]{1}, 1));
    }
}
