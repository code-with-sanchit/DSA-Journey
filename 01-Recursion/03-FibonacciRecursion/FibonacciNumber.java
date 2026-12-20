/**
 * Problem: Find the Nth Fibonacci number
 * Difficulty: Easy
 * Pattern: Recursion / Dynamic Programming
 * Approach: Plain recursion, then memoization, then constant-space iteration.
 * TC: O(2^N) brute, O(N) better/optimal
 * SC: O(N) brute/better, O(1) optimal
 */

import java.util.Arrays;

class FibonacciNumber {

    // Brute: plain recursion
    static int fibBrute(int n) {
        if (n < 0) {
            return -1;
        }
        if (n <= 1) {
            return n;
        }
        return fibBrute(n - 1) + fibBrute(n - 2);
    }

    // Better: top-down memoization
    static int fibMemoHelper(int n, int[] dp) {
        if (n <= 1) {
            return n;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        dp[n] = fibMemoHelper(n - 1, dp) + fibMemoHelper(n - 2, dp);
        return dp[n];
    }

    static int fibBetter(int n) {
        if (n < 0) {
            return -1;
        }
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return fibMemoHelper(n, dp);
    }
}
