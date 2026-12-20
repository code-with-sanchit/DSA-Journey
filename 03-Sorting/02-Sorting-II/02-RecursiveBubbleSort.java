/**
 * Problem: Sort an integer array using recursive Bubble Sort
 * Difficulty: Easy
 * Pattern: Recursion / Comparison Sort
 * Approach: Perform one pass pushing the largest value to index n - 1, then recurse for n - 1 with early exit.
 * TC: O(N^2) worst/average, O(N) best
 * SC: O(N) recursion stack
 */

import java.util.Arrays;

class RecursiveBubbleSort {

    // Brute: always recurses down to length 1
    static void sortBasic(int[] arr, int n) {
        if (n <= 1) {
            return;
        }
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }
        sortBasic(arr, n - 1);
    }
}
