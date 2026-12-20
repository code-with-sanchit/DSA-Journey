/**
 * Problem: Find the length of the longest contiguous subarray whose sum is 0
 * Difficulty: Medium
 * Pattern: Prefix Sum + HashMap
 * Approach: Check every subarray sum as brute, or record earliest index of each prefix sum in a HashMap.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.HashMap;
import java.util.Map;

class LargestSubarrayWithZeroSum {

    // Brute: check all subarrays with running sum
    static int maxLenBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum == 0) {
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
