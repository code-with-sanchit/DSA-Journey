/**
 * Problem: Distribute minimum candies so every child gets >= 1 and higher-rated neighbors get strictly more
 * Difficulty: Hard
 * Pattern: Two-Pass Greedy / Slope Peak Counting
 * Approach: Left-to-right and right-to-left passes as better, or single-pass slope peak math as optimal O(1) space.
 * TC: O(N)
 * SC: O(N) better, O(1) optimal
 */

import java.util.Arrays;

class Candy {

    // Better: two passes storing max requirement from left and right
    static int candyBetter(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        int n = ratings.length;
        int[] left = new int[n];
        Arrays.fill(left, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) left[i] = left[i - 1] + 1;
        }
        int total = left[n - 1], right = 1;
        for (int i = n - 2; i >= 0; i--) {
            right = (ratings[i] > ratings[i + 1]) ? right + 1 : 1;
            total += Math.max(left[i], right);
        }
        return total;
    }
}
