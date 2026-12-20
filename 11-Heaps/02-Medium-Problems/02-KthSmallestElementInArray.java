/**
 * Problem: Find the Kth smallest element in an unsorted array
 * Difficulty: Medium
 * Pattern: Max-Heap of Size K
 * Approach: Sort copy as brute, or keep a max-heap of size K as optimal heap solution.
 * TC: O(N log N) brute, O(N log K) optimal
 * SC: O(N) brute copy, O(K) optimal
 */

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

class KthSmallestElementInArray {

    // Brute: sort copy and read index k - 1
    static int kthBrute(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return -1;
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy[k - 1];
    }

    // Optimal (heap): maintain max-heap of k smallest seen elements
    static int kthHeap(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return -1;
        PriorityQueue<Integer> maxH = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            maxH.offer(num);
            if (maxH.size() > k) maxH.poll();
        }
        return maxH.peek();
    }

    public static void main(String[] args) {
        System.out.println(kthBrute(new int[]{7, 10, 4, 3, 20, 15}, 3));
        System.out.println(kthHeap(new int[]{7, 10, 4, 20, 15}, 4));
        System.out.println(kthHeap(new int[]{1, 2}, 5));
    }
}
