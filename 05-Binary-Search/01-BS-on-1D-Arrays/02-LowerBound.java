/**
 * Problem: Find smallest index i in sorted array such that arr[i] >= x (else array length)
 * Difficulty: Easy
 * Pattern: Binary Search (Bound)
 * Approach: Scan from left as brute, or binary search shrinking high when arr[mid] >= x.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class LowerBound {

    // Brute: first index with value >= x
    static int lowerBoundBrute(int[] arr, int x) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= x) {
                return i;
            }
        }
        return arr.length;
    }
}
