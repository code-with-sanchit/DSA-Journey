/**
 * Problem: Find minimum CPU intervals to finish all tasks with cooldown N between identical tasks
 * Difficulty: Medium
 * Pattern: Max-Heap Simulation / Greedy Formula
 * Approach: Simulate rounds with max-heap + cooldown queue as better, or compute frame formula in O(N) as optimal.
 * TC: O(T log 26) simulation, O(T) formula
 * SC: O(1)
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

class TaskScheduler {

    // Better: simulate cycles of size n + 1 using a max-heap
    static int leastIntervalHeap(char[] tasks, int n) {
        if (tasks == null || tasks.length == 0) return 0;
        int[] freq = new int[26];
        for (char c : tasks) freq[c - 'A']++;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int f : freq) if (f > 0) pq.offer(f);
        int time = 0;
        while (!pq.isEmpty()) {
            List<Integer> next = new ArrayList<>();
            int cycle = n + 1;
            int done = 0;
            while (cycle > 0 && !pq.isEmpty()) {
                int f = pq.poll() - 1;
                if (f > 0) next.add(f);
                done++;
                cycle--;
            }
            for (int f : next) pq.offer(f);
            time += pq.isEmpty() ? done : (n + 1);
        }
        return time;
    }
}
