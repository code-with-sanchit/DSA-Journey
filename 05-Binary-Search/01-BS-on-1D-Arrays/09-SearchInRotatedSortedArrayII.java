/**
 * Problem: Search if target exists in a rotated sorted array that may contain duplicates
 * Difficulty: Medium
 * Pattern: Binary Search with Duplicate Shrinking
 * Approach: Linear scan as brute, or shrink low/high when arr[low] == arr[mid] == arr[high].
 * TC: O(N) worst case, O(log N) average
 * SC: O(1)
 */

class SearchInRotatedSortedArrayII {

    // Brute: linear scan
    static boolean searchBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        for (int num : arr) {
            if (num == target) return true;
        }
        return false;
    }
}
