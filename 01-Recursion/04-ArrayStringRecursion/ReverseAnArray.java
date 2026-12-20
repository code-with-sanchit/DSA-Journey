/**
 * Problem: Reverse an integer array
 * Difficulty: Easy
 * Pattern: Two Pointers / Recursion
 * Approach: Copy into a new array backwards, swap recursively, or swap iteratively in place.
 * TC: O(N)
 * SC: O(N) brute/better, O(1) optimal
 */

import java.util.Arrays;

class ReverseAnArray {

    // Brute: copy elements into a temp array in reverse order
    static void reverseBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            temp[i] = arr[n - 1 - i];
        }
        System.arraycopy(temp, 0, arr, 0, n);
    }
}
