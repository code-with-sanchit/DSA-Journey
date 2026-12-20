/**
 * Problem: Compute x raised to power n
 * Difficulty: Medium
 * Pattern: Binary Exponentiation
 * Approach: Multiply x n times for brute, then halve exponent recursively or iteratively.
 * TC: O(|n|) brute, O(log |n|) better/optimal
 * SC: O(1) brute/optimal, O(log |n|) better
 */

class PowXN {

    // Brute: multiply x in a loop
    static double powBrute(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        double ans = 1.0;
        for (long i = 0; i < exp; i++) {
            ans *= x;
        }
        return ans;
    }
}
