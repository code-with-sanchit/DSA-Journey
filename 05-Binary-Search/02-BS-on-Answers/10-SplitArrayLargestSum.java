/**
 * Problem: Split array into K non-empty contiguous subarrays minimizing the largest subarray sum
 * Difficulty: Hard
 * Pattern: Binary Search on Answer
 * Approach: Try every max sum in [max..sum] as brute, or binary search using greedy subarray counting.
 * TC: O(N * (sum - max)) brute, O(N log(sum - max)) optimal
 * SC: O(1)
 */

class SplitArrayLargestSum {

    static int countParts(int[] arr, long maxSum) {
        int parts = 1;
        long cur = 0;
        for (int num : arr) {
            if (cur + num > maxSum) {
                parts++;
                cur = num;
            } else {
                cur += num;
            }
        }
        return parts;
    }

    // Brute: linear scan of feasible max subarray sums
    static int splitBrute(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) {
            return -1;
        }
        long low = 0, high = 0;
        for (int num : arr) {
            low = Math.max(low, num);
            high += num;
        }
        for (long cap = low; cap <= high; cap++) {
            if (countParts(arr, cap) <= k) return (int) cap;
        }
        return (int) high;
    }
}
