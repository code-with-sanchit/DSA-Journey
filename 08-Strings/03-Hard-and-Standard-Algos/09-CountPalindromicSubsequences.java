/**
 * Problem: Count total palindromic subsequences (not necessarily distinct) in a string modulo 1e9 + 7
 * Difficulty: Hard
 * Pattern: Interval Dynamic Programming
 * Approach: Plain recursion as brute, memoized recursion as better, bottom-up gap DP as optimal.
 * TC: O(2^N) brute, O(N^2) better/optimal
 * SC: O(N^2)
 */

import java.util.Arrays;

class CountPalindromicSubsequences {

    static final long MOD = 1_000_000_007L;

    // Brute: recursive interval count
    static long rec(String s, int i, int j) {
        if (i > j) return 0;
        if (i == j) return 1;
        if (s.charAt(i) == s.charAt(j)) {
            return (1 + rec(s, i + 1, j) + rec(s, i, j - 1)) % MOD;
        }
        return (rec(s, i + 1, j) + rec(s, i, j - 1) - rec(s, i + 1, j - 1) + MOD) % MOD;
    }

    // Better: memoized recursion
    static long memo(String s, int i, int j, long[][] dp) {
        if (i > j) return 0;
        if (i == j) return 1;
        if (dp[i][j] != -1) return dp[i][j];
        if (s.charAt(i) == s.charAt(j)) {
            dp[i][j] = (1 + memo(s, i + 1, j, dp) + memo(s, i, j - 1, dp)) % MOD;
        } else {
            dp[i][j] = (memo(s, i + 1, j, dp) + memo(s, i, j - 1, dp) - memo(s, i + 1, j - 1, dp) + MOD) % MOD;
        }
        return dp[i][j];
    }

    static long countBetter(String s) {
        if (s == null || s.isEmpty()) return 0;
        int n = s.length();
        long[][] dp = new long[n][n];
        for (long[] row : dp) Arrays.fill(row, -1);
        return memo(s, 0, n - 1, dp);
    }

    // Optimal: bottom-up interval DP by substring length
    static long countOptimal(String s) {
        if (s == null || s.isEmpty()) return 0;
        int n = s.length();
        long[][] dp = new long[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = (1 + dp[i + 1][j] + dp[i][j - 1]) % MOD;
                } else {
                    dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1] + MOD) % MOD;
                }
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(rec("abcd", 0, 3));
        System.out.println(countBetter("aab"));
        System.out.println(countOptimal("aaaa"));
    }
}
