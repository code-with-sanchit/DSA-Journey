/**
 * Problem: Count number of combinations (unlimited supply) that make up amount
 * Difficulty: Medium
 * Pattern: Unbounded Knapsack Counting DP
 * Approach: Outer loop over coins, inner forward loop over amount avoids counting permutations twice.
 * TC: O(N * amount)
 * SC: O(amount)
 */

class CoinChangeII {

    static int change(int amount, int[] coins) {
        if (amount < 0) return 0;
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        if (coins != null) {
            for (int c : coins) {
                for (int a = c; a <= amount; a++) {
                    dp[a] += dp[a - c];
                }
            }
        }
        return dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(change(5, new int[]{1, 2, 5}));
        System.out.println(change(3, new int[]{2}));
        System.out.println(change(10, new int[]{10}));
    }
}
