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

    // Optimal: equal prefix sums mean subarray between them sums to zero
    static int maxLenOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        Map<Long, Integer> firstIdx = new HashMap<>();
        long sum = 0;
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == 0) {
                best = i + 1;
            } else if (firstIdx.containsKey(sum)) {
                best = Math.max(best, i - firstIdx.get(sum));
            } else {
                firstIdx.put(sum, i);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxLenBrute(new int[]{15, -2, 2, -8, 1, 7, 10, 23}));
        System.out.println(maxLenOptimal(new int[]{9, -3, 3, -1, 6, -5}));
        System.out.println(maxLenOptimal(new int[]{1, 2, 3}));
    }
}
