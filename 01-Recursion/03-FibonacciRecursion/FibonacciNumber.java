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

    // Optimal: keep only previous two values
    static int fibOptimal(int n) {
        if (n < 0) {
            return -1;
        }
        if (n <= 1) {
            return n;
        }
        int prev2 = 0;
        int prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println("brute fib(6): " + fibBrute(6));
        System.out.println("better fib(10): " + fibBetter(10));
        System.out.println("optimal fib(10): " + fibOptimal(10));
    }
}
