/**
 * Problem: Maximize value inside capacity W when items can be broken fractionally
 * Difficulty: Medium
 * Pattern: Greedy Value-per-Weight Sort
 * Approach: Sort items descending by value/weight ratio and greedily take full or partial items.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.Arrays;

class FractionalKnapsack {

    static double maxValue(int[] values, int[] weights, int cap) {
        if (values == null || weights == null || cap <= 0 || values.length == 0) return 0.0;
        int n = values.length;
        int[][] items = new int[n][2];
        for (int i = 0; i < n; i++) { items[i][0] = values[i]; items[i][1] = weights[i]; }
        Arrays.sort(items, (a, b) -> Double.compare((double) b[0] / b[1], (double) a[0] / a[1]));
        double total = 0.0;
        int rem = cap;
        for (int[] it : items) {
            if (rem == 0) break;
            if (it[1] <= rem) {
                total += it[0];
                rem -= it[1];
            } else {
                total += ((double) it[0] / it[1]) * rem;
                rem = 0;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.printf("%.2f%n", maxValue(new int[]{60, 100, 120}, new int[]{10, 20, 30}, 50));
        System.out.printf("%.2f%n", maxValue(new int[]{500}, new int[]{30}, 10));
    }
}
