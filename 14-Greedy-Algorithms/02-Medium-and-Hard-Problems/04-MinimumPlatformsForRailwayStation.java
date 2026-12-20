/**
 * Problem: Find minimum number of railway platforms needed so no train waits
 * Difficulty: Medium
 * Pattern: Sweep Line Two Pointers
 * Approach: Sort arrival and departure arrays separately; advance pointers tracking max concurrent trains.
 * TC: O(N log N)
 * SC: O(1) extra
 */

import java.util.Arrays;

class MinimumPlatformsForRailwayStation {

    static int findPlatform(int[] arr, int[] dep) {
        if (arr == null || dep == null || arr.length == 0 || arr.length != dep.length) return 0;
        int[] a = Arrays.copyOf(arr, arr.length);
        int[] d = Arrays.copyOf(dep, dep.length);
        Arrays.sort(a);
        Arrays.sort(d);
        int i = 0, j = 0, needed = 0, best = 0;
        while (i < a.length && j < d.length) {
            if (a[i] <= d[j]) {
                needed++;
                best = Math.max(best, needed);
                i++;
            } else {
                needed--;
                j++;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(findPlatform(new int[]{900,940,950,1100,1500,1800}, new int[]{910,1200,1120,1130,1900,2000}));
        System.out.println(findPlatform(new int[]{900,1100,1235}, new int[]{1000,1200,1240}));
    }
}
