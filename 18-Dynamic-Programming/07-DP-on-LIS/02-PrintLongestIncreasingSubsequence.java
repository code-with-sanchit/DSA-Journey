/**
 * Problem: Reconstruct one longest strictly increasing subsequence
 * Difficulty: Medium
 * Pattern: LIS DP + Parent Backpointer
 * Approach: Track dp[i] and prev[i]; walk back from index achieving max dp[i] and reverse.
 * TC: O(N^2)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class PrintLongestIncreasingSubsequence {

    static List<Integer> printLIS(int[] nums) {
        List<Integer> res = new ArrayList<>();
        if (nums == null || nums.length == 0) return res;
        int n = nums.length;
        int[] dp = new int[n], prev = new int[n];
        Arrays.fill(dp, 1);
        int bestIdx = 0;
        for (int i = 0; i < n; i++) {
            prev[i] = i;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[bestIdx]) bestIdx = i;
        }
        int cur = bestIdx;
        while (prev[cur] != cur) {
            res.add(nums[cur]);
            cur = prev[cur];
        }
        res.add(nums[cur]);
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(printLIS(new int[]{5, 4, 11, 1, 16, 8}));
        System.out.println(printLIS(new int[]{10, 22, 9, 33, 21, 50, 41, 60}));
    }
}
