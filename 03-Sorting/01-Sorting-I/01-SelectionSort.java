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

    // Optimal (iterative form): constant extra space
    static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11};
        sort(a);
        System.out.println(Arrays.toString(a));

        int[] b = {5, 1, 4, 2, 8};
        sortRecursive(b, 0);
        System.out.println(Arrays.toString(b));

        int[] c = {1};
        sort(c);
        System.out.println(Arrays.toString(c));
    }
}
