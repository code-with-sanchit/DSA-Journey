/**
 * Problem: Minimum number of coins (unbounded supply) to make up amount (or -1 if impossible)
 * Difficulty: Medium
 * Pattern: Unbounded Knapsack DP
 * Approach: Fill 1D dp[amt] iterating forward over amounts for each coin denomination.
 * TC: O(N * amount)
 * SC: O(amount)
 */

import java.util.Arrays;

class MinimumCoins {

    static int coinChange(int[] coins, int amount) {
        if (amount < 0) return -1;
        if (amount == 0) return 0;
        if (coins == null || coins.length == 0) return -1;
        int INF = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int c : coins) {
            for (int a = c; a <= amount; a++) {
                dp[a] = Math.min(dp[a], 1 + dp[a - c]);
            }
        }
        return (dp[amount] >= INF) ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(coinChange(new int[]{1, 2, 5}, 11));
        System.out.println(coinChange(new int[]{2}, 3));
        System.out.println(coinChange(new int[]{1}, 0));
    }
}
