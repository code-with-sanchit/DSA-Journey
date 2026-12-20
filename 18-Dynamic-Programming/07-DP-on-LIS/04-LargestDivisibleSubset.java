/**
 * Problem: Find largest subset where every pair (a, b) satisfies a % b == 0 or b % a == 0
 * Difficulty: Medium
 * Pattern: Sort + LIS DP with Backpointers
 * Approach: Sort array ascending, run LIS checking nums[i] % nums[j] == 0, and reconstruct subset.
 * TC: O(N^2)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class LargestDivisibleSubset {

    static List<Integer> largestSubset(int[] nums) {
        List<Integer> res = new ArrayList<>();
        if (nums == null || nums.length == 0) return res;
        int[] a = Arrays.copyOf(nums, nums.length);
        Arrays.sort(a);
        int n = a.length;
        int[] dp = new int[n], prev = new int[n];
        Arrays.fill(dp, 1);
        int bestIdx = 0;
        for (int i = 0; i < n; i++) {
            prev[i] = i;
            for (int j = 0; j < i; j++) {
                if (a[i] % a[j] == 0 && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[bestIdx]) bestIdx = i;
        }
        int cur = bestIdx;
        while (prev[cur] != cur) {
            res.add(a[cur]);
            cur = prev[cur];
        }
        res.add(a[cur]);
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(largestSubset(new int[]{1, 2, 4, 8}));
        System.out.println(largestSubset(new int[]{1, 16, 7, 8, 4}));
    }
}
