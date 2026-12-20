/**
 * Problem: Max profit with at most 2 completed transactions
 * Difficulty: Hard
 * Pattern: Constant-State DP
 * Approach: Track buy1, sell1, buy2, sell2 best balances across each price.
 * TC: O(N)
 * SC: O(1)
 */

class BuyAndSellStockIII {

    static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int p : prices) {
            buy1 = Math.max(buy1, -p);
            sell1 = Math.max(sell1, buy1 + p);
            buy2 = Math.max(buy2, sell1 - p);
            sell2 = Math.max(sell2, buy2 + p);
        }
        return sell2;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4}));
        System.out.println(maxProfit(new int[]{1, 2, 3, 4, 5}));
    }
}
