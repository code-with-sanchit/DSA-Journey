/**
 * Problem: Merge all overlapping intervals and return the disjoint result
 * Difficulty: Medium
 * Pattern: Interval Sorting + Single Merge Pass
 * Approach: Sort then scan forward merging inner loop as brute, or merge directly into last output interval in one pass.
 * TC: O(N log N)
 * SC: O(N) for output
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class MergeOverlappingIntervals {

    // Brute: sort intervals and expand each start with an inner scan
    static int[][] mergeBrute(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][0];
        }
        int[][] copy = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            copy[i] = new int[]{intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(copy, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < copy.length; i++) {
            int start = copy[i][0];
            int end = copy[i][1];
            if (!res.isEmpty() && end <= res.get(res.size() - 1)[1]) {
                continue;
            }
            for (int j = i + 1; j < copy.length; j++) {
                if (copy[j][0] <= end) {
                    end = Math.max(end, copy[j][1]);
                } else {
                    break;
                }
            }
            res.add(new int[]{start, end});
        }
        return res.toArray(new int[0][]);
    }

    // Optimal: single pass after sorting comparing against the last merged interval
    static int[][] mergeOptimal(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][0];
        }
        int[][] copy = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            copy[i] = new int[]{intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(copy, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        List<int[]> res = new ArrayList<>();
        for (int[] iv : copy) {
            if (res.isEmpty() || iv[0] > res.get(res.size() - 1)[1]) {
                res.add(new int[]{iv[0], iv[1]});
            } else {
                int[] last = res.get(res.size() - 1);
                last[1] = Math.max(last[1], iv[1]);
            }
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] a = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(mergeBrute(a)));
        System.out.println(Arrays.deepToString(mergeOptimal(new int[][]{{1, 4}, {4, 5}})));
        System.out.println(Arrays.deepToString(mergeOptimal(new int[0][0])));
    }
}
