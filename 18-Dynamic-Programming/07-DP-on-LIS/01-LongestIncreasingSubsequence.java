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

    // Optimal: maintain smallest tail per length via binary search
    static int lisOptimal(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        List<Integer> tails = new ArrayList<>();
        for (int x : nums) {
            int l = 0, r = tails.size();
            while (l < r) {
                int m = l + (r - l) / 2;
                if (tails.get(m) < x) l = m + 1;
                else r = m;
            }
            if (l == tails.size()) tails.add(x);
            else tails.set(l, x);
        }
        return tails.size();
    }

    public static void main(String[] args) {
        System.out.println(lisDP(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        System.out.println(lisOptimal(new int[]{0, 1, 0, 3, 2, 3}));
    }
}
