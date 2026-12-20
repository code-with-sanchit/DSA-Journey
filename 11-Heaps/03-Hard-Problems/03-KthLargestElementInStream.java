/**
 * Problem: Maintain the Kth largest element dynamically as numbers arrive in a stream
 * Difficulty: Easy
 * Pattern: Min-Heap of Size K
 * Approach: Keep only the K largest elements seen so far in a min-heap; top is always the Kth largest.
 * TC: O(log K) per add
 * SC: O(K)
 */

import java.util.PriorityQueue;

class KthLargestElementInStream {

    private final int k;
    private final PriorityQueue<Integer> minH = new PriorityQueue<>();

    KthLargestElementInStream(int k, int[] nums) {
        this.k = k;
        if (nums != null) {
            for (int num : nums) add(num);
        }
    }

    // Optimal: maintain min-heap capped at size k
    int add(int val) {
        if (k <= 0) return -1;
        minH.offer(val);
        if (minH.size() > k) minH.poll();
        return minH.size() < k ? -1 : minH.peek();
    }

    public static void main(String[] args) {
        KthLargestElementInStream st = new KthLargestElementInStream(3, new int[]{4, 5, 8, 2});
        System.out.println(st.add(3));
        System.out.println(st.add(5));
        System.out.println(st.add(10));
    }
}
