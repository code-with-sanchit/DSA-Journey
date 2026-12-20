/**
 * Problem: Find length of the longest strictly increasing subsequence
 * Difficulty: Medium
 * Pattern: 1D DP / Patience Sorting Binary Search
 * Approach: O(N^2) DP array as better, or tails list with lower bound binary search as optimal.
 * TC: O(N^2) better, O(N log N) optimal
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class LongestIncreasingSubsequence {

    // Better: classic O(N^2) DP
    static int lisDP(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length, best = 1;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }
}
