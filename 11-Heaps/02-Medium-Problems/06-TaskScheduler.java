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

    // Optimal: O(N) math formula based on max frequency and tie count
    static int leastIntervalOptimal(char[] tasks, int n) {
        if (tasks == null || tasks.length == 0) return 0;
        int[] freq = new int[26];
        int maxF = 0;
        for (char c : tasks) {
            int f = ++freq[c - 'A'];
            if (f > maxF) maxF = f;
        }
        int maxCount = 0;
        for (int f : freq) if (f == maxF) maxCount++;
        int frames = (maxF - 1) * (n + 1) + maxCount;
        return Math.max(tasks.length, frames);
    }

    public static void main(String[] args) {
        System.out.println(leastIntervalHeap(new char[]{'A','A','A','B','B','B'}, 2));
        System.out.println(leastIntervalOptimal(new char[]{'A','A','A','B','B','B'}, 0));
        System.out.println(leastIntervalOptimal(new char[]{'A','A','A','A','A','A','B','C','D','E','F','G'}, 2));
    }
}
