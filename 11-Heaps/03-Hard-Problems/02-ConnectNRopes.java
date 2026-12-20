/**
 * Problem: Connect N ropes with minimum total cost (cost to merge two ropes is sum of lengths)
 * Difficulty: Easy
 * Pattern: Greedy Min-Heap
 * Approach: Repeatedly merge the two shortest ropes using a min-heap (Huffman merge order).
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.PriorityQueue;

class ConnectNRopes {

    // Optimal greedy: always combine two smallest ropes
    static long minCost(int[] ropes) {
        if (ropes == null || ropes.length <= 1) return 0;
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int r : ropes) pq.offer((long) r);
        long cost = 0;
        while (pq.size() > 1) {
            long merged = pq.poll() + pq.poll();
            cost += merged;
            pq.offer(merged);
        }
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new int[]{4, 3, 2, 6}));
        System.out.println(minCost(new int[]{4, 2, 7, 6, 9}));
        System.out.println(minCost(new int[]{10}));
    }
}
