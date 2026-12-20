/**
 * Problem: Partition non-negative array into two subsets minimizing |sum1 - sum2|
 * Difficulty: Hard
 * Pattern: Subset Sum DP Scan
 * Approach: Build boolean reachability array up to totalSum / 2; pick largest reachable s1.
 * TC: O(N * totalSum)
 * SC: O(totalSum)
 */

class PartitionIntoTwoSubsetsWithMinimumDifference {

    static int minDifference(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int total = 0;
        for (int n : nums) total += n;
        int half = total / 2;
        boolean[] dp = new boolean[half + 1];
        dp[0] = true;
        for (int n : nums) {
            for (int t = half; t >= n; t--) {
                if (dp[t - n]) dp[t] = true;
            }
        }
        for (int s1 = half; s1 >= 0; s1--) {
            if (dp[s1]) return total - 2 * s1;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(minDifference(new int[]{1, 6, 11, 5}));
        System.out.println(minDifference(new int[]{3, 2, 7}));
    }
}
