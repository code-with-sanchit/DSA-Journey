/**
 * Problem: Find the Kth largest element in an unsorted array
 * Difficulty: Medium
 * Pattern: Min-Heap of Size K / Quickselect
 * Approach: Sort as brute, maintain min-heap of size K as better, or quickselect partition as optimal average.
 * TC: O(N log N) brute, O(N log K) better, O(N) average optimal
 * SC: O(N) brute copy, O(K) better, O(1) optimal
 */

import java.util.Arrays;
import java.util.PriorityQueue;

class KthLargestElementInArray {

    // Brute: sort copy and return index n - k
    static int kthBrute(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return -1;
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy[copy.length - k];
    }

    // Better: keep a min-heap of the k largest values seen
    static int kthHeap(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return -1;
        PriorityQueue<Integer> minH = new PriorityQueue<>();
        for (int num : arr) {
            minH.offer(num);
            if (minH.size() > k) minH.poll();
        }
        return minH.peek();
    }

    // Optimal average: Quickselect targeting index n - k
    static int partition(int[] a, int l, int r) {
        int pivot = a[r], store = l;
        for (int i = l; i < r; i++) {
            if (a[i] <= pivot) {
                int t = a[i]; a[i] = a[store]; a[store] = t;
                store++;
            }
        }
        int t = a[store]; a[store] = a[r]; a[r] = t;
        return store;
    }

    static int kthOptimal(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return -1;
        int[] a = Arrays.copyOf(arr, arr.length);
        int target = a.length - k, l = 0, r = a.length - 1;
        while (l <= r) {
            int p = partition(a, l, r);
            if (p == target) return a[p];
            if (p < target) l = p + 1;
            else r = p - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(kthBrute(new int[]{3, 2, 1, 5, 6, 4}, 2));
        System.out.println(kthHeap(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
        System.out.println(kthOptimal(new int[]{7, 10, 4, 3, 20, 15}, 3));
    }
}
