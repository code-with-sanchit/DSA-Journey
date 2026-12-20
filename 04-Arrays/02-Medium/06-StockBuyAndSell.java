/**
 * Problem: Maximize profit from a single buy followed by a single sell
 * Difficulty: Easy
 * Pattern: Running Minimum
 * Approach: Try all (buy, sell) pairs as brute, or track the lowest price seen so far in one pass.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1)
 */

class StockBuyAndSell {

    // Brute: evaluate every buy day before every sell day
    static int maxProfitBrute(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        int best = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                best = Math.max(best, prices[j] - prices[i]);
            }
        }
        return best;
    }
}
