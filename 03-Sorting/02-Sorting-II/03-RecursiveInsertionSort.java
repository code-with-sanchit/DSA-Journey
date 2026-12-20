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

    // Optimal: insert last element by shifting right instead of swapping
    static void sort(int[] arr, int n) {
        if (n <= 1) {
            return;
        }
        sort(arr, n - 1);
        int key = arr[n - 1];
        int j = n - 2;
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;
    }

    public static void main(String[] args) {
        int[] a = {13, 46, 24, 52, 20, 9};
        sortSwap(a, a.length);
        System.out.println(Arrays.toString(a));

        int[] b = {9, 4, 7, 6, 3, 1, 5};
        sort(b, b.length);
        System.out.println(Arrays.toString(b));

        int[] c = {2};
        sort(c, c.length);
        System.out.println(Arrays.toString(c));
    }
}
