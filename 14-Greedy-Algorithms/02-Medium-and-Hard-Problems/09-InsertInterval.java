/**
 * Problem: Insert a new interval into a sorted non-overlapping list of intervals and merge overlaps
 * Difficulty: Medium
 * Pattern: Three-Phase Linear Scan
 * Approach: Add intervals ending before newInterval, merge overlapping ones, then append the rest.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class InsertInterval {

    static int[][] insert(int[][] intervals, int[] newIv) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = (intervals == null) ? 0 : intervals.length;
        while (i < n && intervals[i][1] < newIv[0]) {
            res.add(intervals[i++]);
        }
        int start = newIv[0], end = newIv[1];
        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        res.add(new int[]{start, end});
        while (i < n) res.add(intervals[i++]);
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(insert(new int[][]{{1,3},{6,9}}, new int[]{2,5})));
        System.out.println(Arrays.deepToString(insert(new int[][]{{1,2},{3,5},{6,7},{8,10},{12,16}}, new int[]{4,8})));
    }
}
