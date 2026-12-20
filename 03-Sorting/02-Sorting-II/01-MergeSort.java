/**
 * Problem: Sort an integer array using Merge Sort
 * Difficulty: Medium
 * Pattern: Divide and Conquer
 * Approach: Split array into halves recursively and merge sorted halves; iterative bottom-up avoids recursion stack.
 * TC: O(N log N) in all cases
 * SC: O(N)
 */

import java.util.Arrays;

class MergeSort {

    static void merge(int[] arr, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= high) {
            temp[k++] = arr[j++];
        }
        System.arraycopy(temp, 0, arr, low, temp.length);
    }

    // Brute (top-down recursive): standard divide and conquer merge sort
    static void sortRecursive(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        sortRecursive(arr, low, mid);
        sortRecursive(arr, mid + 1, high);
        merge(arr, low, mid, high);
    }
}
