/**
 * Problem: Demonstrate recursion -> memoization -> tabulation -> space optimization on Fibonacci
 * Difficulty: Easy
 * Pattern: DP Progression
 * Approach: Compute nth Fibonacci number progressing from O(2^N) recursion down to O(N) time, O(1) space.
 * TC: O(2^N) brute, O(N) better/optimal
 * SC: O(N) brute/better, O(1) optimal
 */

import java.util.Arrays;

class IntroductionToDP {

    // Brute: plain recursion
    static int fibRec(int n) {
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    // Better: top-down memoization
    static int fibMemoHelper(int n, int[] dp) {
        if (n <= 1) return n;
        if (dp[n] != -1) return dp[n];
        return dp[n] = fibMemoHelper(n - 1, dp) + fibMemoHelper(n - 2, dp);
    }

    static int fibMemo(int n) {
        if (n < 0) return -1;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return fibMemoHelper(n, dp);
    }

    // Optimal: O(1) space bottom-up iteration
    static int fibOptimal(int n) {
        if (n < 0) return -1;
        if (n <= 1) return n;
        int prev2 = 0, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(fibRec(6));
        System.out.println(fibMemo(10));
        System.out.println(fibOptimal(10));
    }
}
