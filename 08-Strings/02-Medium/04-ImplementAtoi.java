/**
 * Problem: Implement string-to-integer (atoi) with trimming, sign, and 32-bit clamping
 * Difficulty: Medium
 * Pattern: State / Linear Parsing
 * Approach: Skip leading spaces, read optional +/- sign, accumulate digits clamping on int overflow.
 * TC: O(N)
 * SC: O(1)
 */

class ImplementAtoi {

    // Optimal: single pass parsing with overflow clamping
    static int myAtoi(String s) {
        if (s == null || s.isEmpty()) return 0;
        int i = 0, n = s.length();
        while (i < n && s.charAt(i) == ' ') i++;
        if (i == n) return 0;
        int sign = 1;
        if (s.charAt(i) == '+' || s.charAt(i) == '-') {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }
        long acc = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            acc = acc * 10 + (s.charAt(i) - '0');
            if (sign * acc >= Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign * acc <= Integer.MIN_VALUE) return Integer.MIN_VALUE;
            i++;
        }
        return (int) (sign * acc);
    }

    public static void main(String[] args) {
        System.out.println(myAtoi("   -42"));
        System.out.println(myAtoi("4193 with words"));
        System.out.println(myAtoi("-91283472332"));
    }
}
