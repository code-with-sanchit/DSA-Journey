/**
 * Problem: Return index of target in sorted distinct array or index where it should be inserted
 * Difficulty: Easy
 * Pattern: Binary Search (Lower Bound)
 * Approach: Scan until arr[i] >= target as brute, or use lower bound binary search.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class SearchInsertPosition {

    // Brute: linear scan for first slot >= target
    static int searchInsertBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= target) {
                return i;
            }
        }
        return arr.length;
    }
}
