/**
 * Problem: Search target in a rotated sorted array with distinct elements
 * Difficulty: Medium
 * Pattern: Binary Search (Half Identification)
 * Approach: Linear scan as brute, or determine which half is sorted at mid and discard the other half.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class SearchInRotatedSortedArrayI {

    // Brute: linear scan
    static int searchBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }
}
