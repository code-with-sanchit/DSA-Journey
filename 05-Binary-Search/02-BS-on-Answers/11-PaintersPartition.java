/**
 * Problem: Partition contiguous boards among K painters to minimize total time taken
 * Difficulty: Hard
 * Pattern: Binary Search on Answer
 * Approach: Check every time limit [maxBoard..sumBoards] as brute, or binary search using greedy painter counting.
 * TC: O(N * (sum - max)) brute, O(N log(sum - max)) optimal
 * SC: O(1)
 */

class PaintersPartition {

    static int paintersNeeded(int[] boards, long maxTime) {
        int painters = 1;
        long cur = 0;
        for (int b : boards) {
            if (cur + b > maxTime) {
                painters++;
                cur = b;
            } else {
                cur += b;
            }
        }
        return painters;
    }

    // Brute: try every candidate time limit
    static int minTimeBrute(int[] boards, int k) {
        if (boards == null || boards.length == 0 || k <= 0) {
            return -1;
        }
        long low = 0, high = 0;
        for (int b : boards) {
            low = Math.max(low, b);
            high += b;
        }
        for (long t = low; t <= high; t++) {
            if (paintersNeeded(boards, t) <= k) return (int) t;
        }
        return (int) high;
    }
}
