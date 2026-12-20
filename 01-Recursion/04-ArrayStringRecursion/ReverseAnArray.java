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

    // Better: swap ends recursively
    static void reverseRecHelper(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        reverseRecHelper(arr, left + 1, right - 1);
    }

    static void reverseRecursive(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        reverseRecHelper(arr, 0, arr.length - 1);
    }
}
