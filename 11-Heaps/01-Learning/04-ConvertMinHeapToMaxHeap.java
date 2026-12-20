/**
 * Problem: Convert a min-heap array into a max-heap array in place
 * Difficulty: Medium
 * Pattern: Bottom-Up Floyd Heapify
 * Approach: Call maxHeapify starting from last non-leaf node (n/2 - 1) down to index 0.
 * TC: O(N)
 * SC: O(1) iterative heapify
 */

import java.util.Arrays;

class ConvertMinHeapToMaxHeap {

    // Optimal O(N): bottom-up max-heapify ignoring leaves
    static void heapify(int[] arr, int n, int i) {
        while (true) {
            int l = 2 * i + 1, r = 2 * i + 2, best = i;
            if (l < n && arr[l] > arr[best]) best = l;
            if (r < n && arr[r] > arr[best]) best = r;
            if (best == i) break;
            int t = arr[i];
            arr[i] = arr[best];
            arr[best] = t;
            i = best;
        }
    }

    static void convertToMaxHeap(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        convertToMaxHeap(a);
        System.out.println(Arrays.toString(a));

        int[] b = {3, 5, 9, 6, 8, 20, 10, 12, 18, 9};
        convertToMaxHeap(b);
        System.out.println(Arrays.toString(b));
    }
}
