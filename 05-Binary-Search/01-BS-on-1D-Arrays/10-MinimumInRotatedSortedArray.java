/**
 * Problem: Find the minimum element in a rotated sorted array with unique values
 * Difficulty: Medium
 * Pattern: Binary Search
 * Approach: Linear scan as brute, or pick minimum of sorted half and continue searching the unsorted half.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class MinimumInRotatedSortedArray {

    // Brute: linear scan for minimum value
    static int findMinBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int min = arr[0];
        for (int num : arr) {
            if (num < min) min = num;
        }
        return min;
    }
}
