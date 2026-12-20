/**
 * Problem: Sort an integer array using Bubble Sort
 * Difficulty: Easy
 * Pattern: In-Place Comparison Sort
 * Approach: Swap adjacent out-of-order pairs per pass; stop early when a full pass makes zero swaps.
 * TC: O(N^2) worst/average, O(N) best with early exit
 * SC: O(1)
 */

import java.util.Arrays;

class BubbleSort {

    // Brute: standard bubble sort always completes all passes
    static void sortBasic(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
