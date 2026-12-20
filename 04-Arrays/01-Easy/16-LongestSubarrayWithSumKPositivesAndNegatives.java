/**
 * Problem: Find length of longest subarray summing to K (positives, negatives, and zeros)
 * Difficulty: Medium
 * Pattern: Prefix Sum + HashMap
 * Approach: Check every subarray as brute, or store first occurrence of each prefix sum in a HashMap.
 *           Two pointers fail with negatives, so prefix sum map is optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.HashMap;
import java.util.Map;

class LongestSubarrayWithSumKPositivesAndNegatives {

    // Brute: check all start and end indices
    static int longestBrute(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum == k) {
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
