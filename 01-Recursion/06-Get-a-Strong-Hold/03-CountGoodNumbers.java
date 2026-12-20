/**
 * Problem: Count good digit strings of length n modulo 1e9 + 7
 * Difficulty: Medium
 * Pattern: Modular Binary Exponentiation
 * Approach: Even positions allow 5 choices (0,2,4,6,8) and odd positions allow 4 choices (2,3,5,7).
 * TC: O(n) brute, O(log n) optimal
 * SC: O(1)
 */

class CountGoodNumbers {

    static final long MOD = 1_000_000_007L;

    // Brute: multiply position choices one by one
    static int countBrute(long n) {
        if (n <= 0) {
            return 0;
        }
        long ans = 1;
        for (long i = 0; i < n; i++) {
            ans = (ans * ((i % 2 == 0) ? 5 : 4)) % MOD;
        }
        return (int) ans;
    }
}
