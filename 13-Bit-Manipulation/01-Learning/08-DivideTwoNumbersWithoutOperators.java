/**
 * Problem: Divide two integers without using *, /, or % operators (clamped to 32-bit int range)
 * Difficulty: Medium
 * Pattern: Exponential Bit Shifting
 * Approach: Repeatedly subtract largest shifted multiple (divisor << k) from dividend using long arithmetic.
 * TC: O((log N)^2)
 * SC: O(1)
 */

class DivideTwoNumbersWithoutOperators {

    static int divide(int dividend, int divisor) {
        if (divisor == 0) return Integer.MAX_VALUE;
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        long quotient = 0;
        while (a >= b) {
            int shift = 0;
            while (a >= (b << (shift + 1))) {
                shift++;
            }
            quotient += (1L << shift);
            a -= (b << shift);
        }
        return (int) (negative ? -quotient : quotient);
    }

    public static void main(String[] args) {
        System.out.println(divide(10, 3));
        System.out.println(divide(7, -3));
        System.out.println(divide(Integer.MIN_VALUE, -1));
    }
}
