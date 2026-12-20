/**
 * Problem: Find length of longest bitonic subsequence (strictly increasing then strictly decreasing)
 * Difficulty: Medium
 * Pattern: Forward LIS + Backward LDS
 * Approach: Compute LIS ending at i and LDS starting at i; take max(inc[i] + dec[i] - 1).
 * TC: O(N^2)
 * SC: O(N)
 */

import java.util.Arrays;

class LongestBitonicSubsequence {

    static int longestBitonic(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length;
        int[] inc = new int[n], dec = new int[n];
        Arrays.fill(inc, 1);
        Arrays.fill(dec, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) inc[i] = Math.max(inc[i], inc[j] + 1);
            }
        }
        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (nums[j] < nums[i]) dec[i] = Math.max(dec[i], dec[j] + 1);
            }
        }
        int best = 1;
        for (int i = 0; i < n; i++) best = Math.max(best, inc[i] + dec[i] - 1);
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestBitonic(new int[]{1, 11, 2, 10, 4, 5, 2, 1}));
        System.out.println(longestBitonic(new int[]{1, 2, 5, 3, 2}));
    }
}
