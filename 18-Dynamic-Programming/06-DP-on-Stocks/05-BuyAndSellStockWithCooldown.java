/**
 * Problem: Max profit with unlimited transactions and 1-day cooldown after selling
 * Difficulty: Medium
 * Pattern: 3-State Machine DP
 * Approach: Track hold, sold (just sold today), and rest (can buy tomorrow) in O(1) space.
 * TC: O(N)
 * SC: O(1)
 */

class BuyAndSellStockWithCooldown {

    static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;
        int hold = -prices[0], sold = 0, rest = 0;
        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];
            int prevSold = sold;
            sold = hold + p;
            hold = Math.max(hold, rest - p);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{1, 2, 3, 0, 2}));
        System.out.println(maxProfit(new int[]{4, 9, 0, 4, 10}));
    }
}
