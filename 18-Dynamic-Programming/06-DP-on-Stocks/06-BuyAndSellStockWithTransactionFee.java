/**
 * Problem: Max profit with unlimited transactions paying a flat fee on each sale
 * Difficulty: Medium
 * Pattern: 2-State DP
 * Approach: Maintain cash (not holding) and hold states updating both in O(1) space.
 * TC: O(N)
 * SC: O(1)
 */

class BuyAndSellStockWithTransactionFee {

    static int maxProfit(int[] prices, int fee) {
        if (prices == null || prices.length < 2) return 0;
        int cash = 0, hold = -prices[0];
        for (int i = 1; i < prices.length; i++) {
            cash = Math.max(cash, hold + prices[i] - fee);
            hold = Math.max(hold, cash - prices[i]);
        }
        return cash;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{1, 3, 2, 8, 4, 9}, 2));
        System.out.println(maxProfit(new int[]{1, 3, 7, 5, 10, 3}, 3));
    }
}
