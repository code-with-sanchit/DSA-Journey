/**
 * Problem: Sort an integer array using Selection Sort
 * Difficulty: Easy
 * Pattern: In-Place Comparison Sort
 * Approach: Repeatedly pick the minimum element from the unsorted suffix and swap it to the front.
 *           Only one standard selection sort algorithm exists; iterative and recursive forms are shown.
 * TC: O(N^2) in all cases
 * SC: O(1) iterative, O(N) recursive stack
 */

import java.util.Arrays;

class SelectionSort {

    // Brute (recursive form): find min for index start and recurse
    static void sortRecursive(int[] arr, int start) {
        if (arr == null || start >= arr.length - 1) {
            return;
        }
        int minIdx = start;
        for (int j = start + 1; j < arr.length; j++) {
            if (arr[j] < arr[minIdx]) {
                minIdx = j;
            }
        }
        int temp = arr[start];
        arr[start] = arr[minIdx];
        arr[minIdx] = temp;
        sortRecursive(arr, start + 1);
    }
}
