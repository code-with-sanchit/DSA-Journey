/**
 * Problem: Compute x^n for floating-point base x and signed 32-bit exponent n
 * Difficulty: Medium
 * Pattern: Binary Exponentiation
 * Approach: Repeatedly square base while halving exponent (using long to handle Integer.MIN_VALUE).
 * TC: O(log |n|)
 * SC: O(1)
 */

class PowXN {

    static double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        double ans = 1.0;
        while (exp > 0) {
            if ((exp & 1L) == 1L) ans *= x;
            x *= x;
            exp >>= 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(myPow(2.0, 10));
        System.out.println(myPow(2.0, -2));
        System.out.println(myPow(3.0, 5));
    }
}
