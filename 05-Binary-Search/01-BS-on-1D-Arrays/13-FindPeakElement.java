/**
 * Problem: Find the index of any peak element (strictly greater than its neighbors)
 * Difficulty: Medium
 * Pattern: Binary Search on Slope
 * Approach: Check every index linearly as brute, or climb toward the higher neighbor with binary search.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class FindPeakElement {

    // Brute: scan checking left and right neighbors
    static int peakBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            boolean leftOk = (i == 0) || arr[i] > arr[i - 1];
            boolean rightOk = (i == n - 1) || arr[i] > arr[i + 1];
            if (leftOk && rightOk) {
                return i;
            }
        }
        return -1;
    }
}
