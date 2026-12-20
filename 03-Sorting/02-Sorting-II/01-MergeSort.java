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

    // Optimal (bottom-up iterative): avoids recursion call stack overhead
    static void sortIterative(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        for (int size = 1; size < n; size *= 2) {
            for (int low = 0; low < n - size; low += 2 * size) {
                int mid = low + size - 1;
                int high = Math.min(low + 2 * size - 1, n - 1);
                merge(arr, low, mid, high);
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {38, 27, 43, 3, 9, 82, 10};
        sortRecursive(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));

        int[] b = {5, 2, 4, 6, 1, 3};
        sortIterative(b);
        System.out.println(Arrays.toString(b));

        int[] c = {42};
        sortIterative(c);
        System.out.println(Arrays.toString(c));
    }
}
