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
}
