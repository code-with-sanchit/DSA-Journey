/**
 * Problem: Merge all overlapping intervals in a collection
 * Difficulty: Medium
 * Pattern: Sorting + Greedy Merge
 * Approach: Sort by start time and merge each interval overlapping the last output interval.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class MergeIntervals {

    static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return new int[0][0];
        int[][] copy = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) copy[i] = new int[]{intervals[i][0], intervals[i][1]};
        Arrays.sort(copy, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        List<int[]> res = new ArrayList<>();
        for (int[] iv : copy) {
            if (res.isEmpty() || iv[0] > res.get(res.size() - 1)[1]) {
                res.add(new int[]{iv[0], iv[1]});
            } else {
                res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], iv[1]);
            }
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(merge(new int[][]{{1,3},{2,6},{8,10},{15,18}})));
        System.out.println(Arrays.deepToString(merge(new int[][]{{1,4},{4,5}})));
    }
}
