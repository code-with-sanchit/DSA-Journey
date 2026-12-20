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
}
