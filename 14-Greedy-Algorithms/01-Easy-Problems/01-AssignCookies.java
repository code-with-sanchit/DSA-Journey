/**
 * Problem: Maximize number of content children given greed factors and cookie sizes
 * Difficulty: Easy
 * Pattern: Sorting + Greedy Two Pointers
 * Approach: Sort both arrays; assign smallest cookie that satisfies the least greedy remaining child.
 * TC: O(N log N + M log M)
 * SC: O(1) extra
 */

import java.util.Arrays;

class AssignCookies {

    static int findContentChildren(int[] g, int[] s) {
        if (g == null || s == null || g.length == 0 || s.length == 0) return 0;
        int[] greed = Arrays.copyOf(g, g.length);
        int[] cookie = Arrays.copyOf(s, s.length);
        Arrays.sort(greed);
        Arrays.sort(cookie);
        int child = 0, ck = 0;
        while (child < greed.length && ck < cookie.length) {
            if (cookie[ck] >= greed[child]) child++;
            ck++;
        }
        return child;
    }

    public static void main(String[] args) {
        System.out.println(findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));
        System.out.println(findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}));
    }
}
