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

    // Better: recursive fast exponentiation
    static double fastRec(double x, long exp) {
        if (exp == 0) {
            return 1.0;
        }
        double half = fastRec(x, exp / 2);
        if (exp % 2 == 0) {
            return half * half;
        }
        return half * half * x;
    }

    static double powRecursive(double x, int n) {
        long exp = n;
        if (exp < 0) {
            return 1.0 / fastRec(x, -exp);
        }
        return fastRec(x, exp);
    }

    // Optimal: iterative binary exponentiation
    static double powOptimal(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        double ans = 1.0;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                ans *= x;
            }
            x *= x;
            exp >>= 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(powBrute(2.0, 10));
        System.out.println(powRecursive(2.0, -2));
        System.out.println(powOptimal(2.1, 3));
    }
}
