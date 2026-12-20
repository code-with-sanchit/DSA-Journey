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

    // Optimal: binary search over [maxElement..totalSum]
    static int splitOptimal(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) {
            return -1;
        }
        long low = 0, high = 0;
        for (int num : arr) {
            low = Math.max(low, num);
            high += num;
        }
        long ans = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (countParts(arr, mid) <= k) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) ans;
    }

    public static void main(String[] args) {
        System.out.println(splitBrute(new int[]{7, 2, 5, 10, 8}, 2));
        System.out.println(splitOptimal(new int[]{1, 2, 3, 4, 5}, 2));
        System.out.println(splitOptimal(new int[]{1, 4, 4}, 3));
    }
}
