/**
 * Problem: Count total contiguous subarrays whose sum equals K
 * Difficulty: Medium
 * Pattern: Prefix Sum + HashMap
 * Approach: Nested running sum as brute, or count prefix sum frequencies in a HashMap in one pass.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.HashMap;
import java.util.Map;

class CountSubarrayWithGivenSum {

    // Brute: check running sum for every subarray [i..j]
    static int countBrute(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum == k) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    // Optimal: map prefix sum value to how many times it has appeared
    static int countOptimal(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        Map<Long, Integer> freq = new HashMap<>();
        freq.put(0L, 1);
        long sum = 0;
        int cnt = 0;
        for (int num : arr) {
            sum += num;
            cnt += freq.getOrDefault(sum - k, 0);
            freq.put(sum, freq.getOrDefault(sum, 0) + 1);
        }
        return cnt;
    }

    public static void main(String[] args) {
        System.out.println(countBrute(new int[]{1, 1, 1}, 2));
        System.out.println(countOptimal(new int[]{1, 2, 3}, 3));
        System.out.println(countOptimal(new int[]{3, -3, 1, 1, 1}, 3));
    }
}
