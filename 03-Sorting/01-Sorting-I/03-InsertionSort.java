/**
 * Problem: Sort an integer array using Insertion Sort
 * Difficulty: Easy
 * Pattern: In-Place Comparison Sort
 * Approach: Grow a sorted prefix by swapping or shifting each new element left into its correct slot.
 * TC: O(N^2) worst/average, O(N) best when already sorted
 * SC: O(1)
 */

import java.util.Arrays;

class InsertionSort {

    // Brute: swap each element leftwards until in place
    static void sortSwap(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            int j = i;
            while (j > 0 && arr[j - 1] > arr[j]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
    }

    // Optimal: shift larger elements right instead of full swaps
    static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] a = {12, 11, 13, 5, 6};
        sortSwap(a);
        System.out.println(Arrays.toString(a));

        int[] b = {9, 7, 5, 3, 1};
        sort(b);
        System.out.println(Arrays.toString(b));

        int[] c = {1, 2, 3};
        sort(c);
        System.out.println(Arrays.toString(c));
    }
}
