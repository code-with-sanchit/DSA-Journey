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
}
