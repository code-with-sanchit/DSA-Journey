/**
 * Problem: Compute stock span (consecutive prior days with price <= today including today)
 * Difficulty: Medium
 * Pattern: Monotonic Stack (Previous Greater)
 * Approach: Walk backwards from each day as brute, or use a decreasing stack of (price, index) as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) extra brute, O(N) optimal
 */

import java.util.Arrays;
import java.util.Stack;

class StockSpanProblem {

    // Brute: count backwards while previous prices <= current price
    static int[] spanBrute(int[] prices) {
        if (prices == null || prices.length == 0) return new int[0];
        int[] res = new int[prices.length];
        for (int i = 0; i < prices.length; i++) {
            int span = 1;
            int j = i - 1;
            while (j >= 0 && prices[j] <= prices[i]) {
                span++;
                j--;
            }
            res[i] = span;
        }
        return res;
    }
}
