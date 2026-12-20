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

    // Optimal: stop early if no swaps happened in a pass
    static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {64, 34, 25, 12, 22, 11, 90};
        sortBasic(a);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 2, 3, 4, 5};
        sort(b);
        System.out.println(Arrays.toString(b));

        int[] c = {5, 3, 1, 4, 2};
        sort(c);
        System.out.println(Arrays.toString(c));
    }
}
