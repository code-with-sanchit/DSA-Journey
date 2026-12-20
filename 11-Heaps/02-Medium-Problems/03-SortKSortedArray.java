/**
 * Problem: Sort a nearly sorted array where each element is at most K positions away from its sorted slot
 * Difficulty: Medium
 * Pattern: Min-Heap Sliding Window
 * Approach: Sort normally as brute, or keep a min-heap of size K + 1 emitting min at each step.
 * TC: O(N log N) brute, O(N log K) optimal
 * SC: O(1) brute, O(K) optimal
 */

import java.util.Arrays;
import java.util.PriorityQueue;

class SortKSortedArray {

    // Brute: full sort ignores the k-sorted guarantee
    static void sortBrute(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        Arrays.sort(arr);
    }

    // Optimal: sliding min-heap of size k + 1
    static void sortKSorted(int[] arr, int k) {
        if (arr == null || arr.length <= 1 || k <= 0) return;
        PriorityQueue<Integer> minH = new PriorityQueue<>();
        int idx = 0;
        for (int num : arr) {
            minH.offer(num);
            if (minH.size() > k) {
                arr[idx++] = minH.poll();
            }
        }
        while (!minH.isEmpty()) arr[idx++] = minH.poll();
    }

    public static void main(String[] args) {
        int[] a = {6, 5, 3, 2, 8, 10, 9};
        sortKSorted(a, 3);
        System.out.println(Arrays.toString(a));

        int[] b = {10, 9, 8, 7, 4, 70, 60, 50};
        sortKSorted(b, 4);
        System.out.println(Arrays.toString(b));
    }
}
