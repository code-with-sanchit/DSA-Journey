/**
 * Problem: Sort an integer array using recursive Insertion Sort
 * Difficulty: Easy
 * Pattern: Recursion / Comparison Sort
 * Approach: Recursively sort the first n - 1 elements, then insert arr[n - 1] into the sorted prefix.
 *           Only one standard recursive formulation exists; swap and shift insertion variants are included.
 * TC: O(N^2) worst/average, O(N) best
 * SC: O(N) recursion stack
 */

import java.util.Arrays;

class RecursiveInsertionSort {

    // Brute: insert last element by swapping leftwards
    static void sortSwap(int[] arr, int n) {
        if (n <= 1) {
            return;
        }
        sortSwap(arr, n - 1);
        int j = n - 1;
        while (j > 0 && arr[j - 1] > arr[j]) {
            int temp = arr[j];
            arr[j] = arr[j - 1];
            arr[j - 1] = temp;
            j--;
        }
    }
}
