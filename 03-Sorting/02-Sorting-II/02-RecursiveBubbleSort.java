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

    // Optimal: exit early if a pass made no swaps
    static void sort(int[] arr, int n) {
        if (n <= 1) {
            return;
        }
        boolean swapped = false;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) {
            return;
        }
        sort(arr, n - 1);
    }

    public static void main(String[] args) {
        int[] a = {5, 1, 4, 2, 8};
        sortBasic(a, a.length);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 2, 3, 4};
        sort(b, b.length);
        System.out.println(Arrays.toString(b));

        int[] c = {13, 46, 24, 52, 20, 9};
        sort(c, c.length);
        System.out.println(Arrays.toString(c));
    }
}
