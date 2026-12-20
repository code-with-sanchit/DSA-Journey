/**
 * Problem: Return the K most frequent elements in an array
 * Difficulty: Medium
 * Pattern: Frequency Map + Min-Heap / Bucket Sort
 * Approach: Min-heap of size K as better, or frequency buckets in O(N) as optimal.
 * TC: O(N log K) better, O(N) optimal
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class KMostFrequentElements {

    // Better: min-heap ordered by frequency capped at size k
    static int[] topKHeap(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return new int[0];
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.put(n, freq.getOrDefault(n, 0) + 1);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            pq.offer(new int[]{e.getKey(), e.getValue()});
            if (pq.size() > k) pq.poll();
        }
        int[] res = new int[pq.size()];
        for (int i = res.length - 1; i >= 0; i--) res[i] = pq.poll()[0];
        return res;
    }
}
