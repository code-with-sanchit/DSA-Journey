/**
 * Problem: Sort an integer array using Quick Sort
 * Difficulty: Medium
 * Pattern: Divide and Conquer / Partitioning
 * Approach: Partition around a pivot (first element vs Lomuto vs middle pivot) and sort subarrays recursively.
 * TC: O(N log N) average, O(N^2) worst case
 * SC: O(log N) average recursion stack
 */

import java.util.Arrays;

class QuickSort {

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Brute (first-element pivot): Hoare-like partition
    static int partitionFirst(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low, j = high;
        while (i < j) {
            while (arr[i] <= pivot && i < high) i++;
            while (arr[j] > pivot && j > low) j--;
            if (i < j) swap(arr, i, j);
        }
        swap(arr, low, j);
        return j;
    }

    static void sortFirstPivot(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int p = partitionFirst(arr, low, high);
        sortFirstPivot(arr, low, p - 1);
        sortFirstPivot(arr, p + 1, high);
    }

    // Optimal (middle pivot): reduces worst case risk on already sorted arrays
    static int partitionMiddle(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        swap(arr, low, mid);
        return partitionFirst(arr, low, high);
    }

    static void sort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int p = partitionMiddle(arr, low, high);
        sort(arr, low, p - 1);
        sort(arr, p + 1, high);
    }

    public static void main(String[] args) {
        int[] a = {10, 7, 8, 9, 1, 5};
        sortFirstPivot(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 2, 3, 4, 5, 6};
        sort(b, 0, b.length - 1);
        System.out.println(Arrays.toString(b));

        int[] c = {4, 2, 4, 1, 3, 2};
        sort(c, 0, c.length - 1);
        System.out.println(Arrays.toString(c));
    }
}
