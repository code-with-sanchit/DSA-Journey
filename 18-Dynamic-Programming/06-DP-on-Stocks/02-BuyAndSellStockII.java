/**
 * Problem: Max profit with unlimited buy/sell transactions (at most 1 share held at a time)
 * Difficulty: Medium
 * Pattern: State-Space DP / Greedy Sum
 * Approach: Sum every positive day-over-day price increase.
 * TC: O(N)
 * SC: O(1)
 */

class BuyAndSellStockII {

    static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
        }
        return profit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        System.out.println(maxProfit(new int[]{1, 2, 3, 4, 5}));
    }
}
