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

    // Optimal O(1) space: sum ascending and descending slopes directly
    static int candyOptimal(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        int n = ratings.length, sum = 1, i = 1;
        while (i < n) {
            if (ratings[i] == ratings[i - 1]) {
                sum += 1;
                i++;
                continue;
            }
            int peak = 1;
            while (i < n && ratings[i] > ratings[i - 1]) {
                peak++;
                sum += peak;
                i++;
            }
            int down = 1;
            while (i < n && ratings[i] < ratings[i - 1]) {
                sum += down;
                down++;
                i++;
            }
            if (down > peak) sum += (down - peak);
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(candyBetter(new int[]{1, 0, 2}));
        System.out.println(candyOptimal(new int[]{1, 2, 2}));
        System.out.println(candyOptimal(new int[]{0, 2, 4, 3, 2, 1, 1, 3, 5, 6, 4, 0, 0}));
    }
}
