/**
 * Problem: Find length of the longest subarray summing to K (non-negative integers)
 * Difficulty: Easy
 * Pattern: Sliding Window / Two Pointers
 * Approach: Check all subarrays as brute, prefix sum map as better, sliding window as optimal for non-negatives.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

import java.util.HashMap;
import java.util.Map;

class LongestSubarraywithSumKPositives {

    // Brute: try every subarray [i..j] keeping running sum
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

    // Better: earliest prefix sum index in HashMap
    static int longestBetter(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        Map<Long, Integer> firstIdx = new HashMap<>();
        long sum = 0;
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == k) {
                best = i + 1;
            }
            if (firstIdx.containsKey(sum - k)) {
                best = Math.max(best, i - firstIdx.get(sum - k));
            }
            firstIdx.putIfAbsent(sum, i);
        }
        return best;
    }
}
