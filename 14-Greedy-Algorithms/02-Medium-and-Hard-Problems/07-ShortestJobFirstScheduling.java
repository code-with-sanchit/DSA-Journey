/**
 * Problem: Compute average waiting time (floor) under Shortest Job First scheduling
 * Difficulty: Easy
 * Pattern: Greedy Sorting
 * Approach: Sort burst times ascending and accumulate waiting time of prior jobs.
 * TC: O(N log N)
 * SC: O(1) extra
 */

import java.util.Arrays;

class ShortestJobFirstScheduling {

    static int averageWaitTime(int[] burst) {
        if (burst == null || burst.length <= 1) return 0;
        int[] b = Arrays.copyOf(burst, burst.length);
        Arrays.sort(b);
        long elapsed = 0, totalWait = 0;
        for (int i = 0; i < b.length; i++) {
            totalWait += elapsed;
            elapsed += b[i];
        }
        return (int) (totalWait / b.length);
    }

    public static void main(String[] args) {
        System.out.println(averageWaitTime(new int[]{4, 3, 7, 1, 2}));
        System.out.println(averageWaitTime(new int[]{1, 2, 3, 4}));
    }
}
