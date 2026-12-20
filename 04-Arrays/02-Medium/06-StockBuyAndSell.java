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

    // Optimal: track minimum price seen before current day
    static int maxProfitOptimal(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        int minPrice = prices[0];
        int best = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                best = Math.max(best, prices[i] - minPrice);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxProfitBrute(new int[]{7, 1, 5, 3, 6, 4}));
        System.out.println(maxProfitOptimal(new int[]{7, 6, 4, 3, 1}));
        System.out.println(maxProfitOptimal(new int[]{2, 4, 1, 7}));
    }
}
