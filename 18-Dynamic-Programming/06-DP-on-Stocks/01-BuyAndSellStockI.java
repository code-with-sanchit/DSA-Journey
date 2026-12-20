/**
 * Problem: Max profit from at most one buy and one sell transaction
 * Difficulty: Easy
 * Pattern: Running Minimum
 * Approach: Track minimum stock price so far and best sell profit in one pass.
 * TC: O(N)
 * SC: O(1)
 */

class BuyAndSellStockI {

    static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;
        int minP = prices[0], best = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minP) minP = prices[i];
            else best = Math.max(best, prices[i] - minP);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        System.out.println(maxProfit(new int[]{7, 6, 4, 3, 1}));
    }
}
