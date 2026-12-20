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

    // Optimal (non-negatives): shrink window from left when sum exceeds k
    static int longestOptimal(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            return 0;
        }
        int left = 0;
        long sum = 0;
        int best = 0;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (left <= right && sum > k) {
                sum -= arr[left++];
            }
            if (sum == k) {
                best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 1, 1, 1, 1, 4, 2, 3};
        System.out.println("brute: " + longestBrute(a, 3));
        System.out.println("better: " + longestBetter(a, 3));
        System.out.println("optimal: " + longestOptimal(new int[]{2, 0, 0, 3}, 3));
    }
}
