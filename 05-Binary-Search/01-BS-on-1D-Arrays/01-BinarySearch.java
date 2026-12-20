/**
 * Problem: Find the index of target in a sorted array (or -1 if missing)
 * Difficulty: Easy
 * Pattern: Binary Search
 * Approach: Linear scan as brute, recursive binary search as better, iterative binary search as optimal.
 * TC: O(N) brute, O(log N) better/optimal
 * SC: O(1) brute/optimal, O(log N) better
 */

class BinarySearch {

    // Brute: linear scan
    static int searchBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
