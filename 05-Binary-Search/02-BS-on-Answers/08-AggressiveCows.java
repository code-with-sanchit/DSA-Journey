/**
 * Problem: Place K cows in stalls to maximize the minimum distance between any two cows
 * Difficulty: Hard
 * Pattern: Binary Search on Answer (Maximize Minimum)
 * Approach: Sort stalls, try distances 1..maxGap linearly as brute, or binary search the largest feasible distance.
 * TC: O(N log N + N * maxGap) brute, O(N log N + N log maxGap) optimal
 * SC: O(1) extra
 */

import java.util.Arrays;

class AggressiveCows {

    static boolean canPlace(int[] stalls, int cows, int dist) {
        int placed = 1;
        int last = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - last >= dist) {
                placed++;
                last = stalls[i];
                if (placed == cows) return true;
            }
        }
        return false;
    }

    // Brute: try every minimum distance from 1 to maxSpan
    static int aggressiveCowsBrute(int[] stalls, int cows) {
        if (stalls == null || cows <= 1 || stalls.length < cows) {
            return -1;
        }
        int[] s = Arrays.copyOf(stalls, stalls.length);
        Arrays.sort(s);
        int limit = s[s.length - 1] - s[0];
        int ans = 0;
        for (int d = 1; d <= limit; d++) {
            if (canPlace(s, cows, d)) ans = d;
            else break;
        }
        return ans;
    }
}
