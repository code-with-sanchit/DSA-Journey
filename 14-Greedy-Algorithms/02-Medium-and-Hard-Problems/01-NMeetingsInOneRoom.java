/**
 * Problem: Maximum number of non-overlapping meetings schedulable in one room
 * Difficulty: Easy
 * Pattern: Activity Selection Greedy
 * Approach: Sort meetings by end time ascending and pick each meeting starting strictly after previous end.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Comparator;

class NMeetingsInOneRoom {

    static int maxMeetings(int[] start, int[] end) {
        if (start == null || end == null || start.length == 0 || start.length != end.length) return 0;
        int n = start.length;
        int[][] m = new int[n][2];
        for (int i = 0; i < n; i++) { m[i][0] = start[i]; m[i][1] = end[i]; }
        Arrays.sort(m, Comparator.comparingInt(a -> a[1]));
        int count = 1, lastEnd = m[0][1];
        for (int i = 1; i < n; i++) {
            if (m[i][0] > lastEnd) {
                count++;
                lastEnd = m[i][1];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(maxMeetings(new int[]{1,3,0,5,8,5}, new int[]{2,4,6,7,9,9}));
        System.out.println(maxMeetings(new int[]{10,12,20}, new int[]{20,25,30}));
    }
}
