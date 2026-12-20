/**
 * Problem: Minimum number of intervals to remove so the rest do not overlap
 * Difficulty: Medium
 * Pattern: Greedy Activity Selection
 * Approach: Sort by end time ascending, count max non-overlapping intervals kept, return n - kept.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Comparator;

class NonOverlappingIntervals {

    static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return 0;
        int[][] copy = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) copy[i] = new int[]{intervals[i][0], intervals[i][1]};
        Arrays.sort(copy, Comparator.comparingInt(a -> a[1]));
        int kept = 1, lastEnd = copy[0][1];
        for (int i = 1; i < copy.length; i++) {
            if (copy[i][0] >= lastEnd) {
                kept++;
                lastEnd = copy[i][1];
            }
        }
        return copy.length - kept;
    }

    public static void main(String[] args) {
        System.out.println(eraseOverlapIntervals(new int[][]{{1,2},{2,3},{3,4},{1,3}}));
        System.out.println(eraseOverlapIntervals(new int[][]{{1,2},{1,2},{1,2}}));
    }
}
