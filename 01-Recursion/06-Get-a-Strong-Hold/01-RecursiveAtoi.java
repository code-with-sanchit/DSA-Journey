/**
 * Problem: Convert a string to a 32-bit signed integer (atoi)
 * Difficulty: Medium
 * Pattern: String Parsing / Recursion
 * Approach: Trim spaces, read optional sign, parse digits iteratively or recursively with overflow clamping.
 * TC: O(N)
 * SC: O(1) iterative, O(N) recursive
 */

class RecursiveAtoi {

    // Brute: iterative parsing with overflow clamping
    static int atoiIterative(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int i = 0;
        int n = s.length();
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        if (i == n) {
            return 0;
        }
        int sign = 1;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }
        long val = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            val = val * 10 + (s.charAt(i) - '0');
            if (sign * val >= Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign * val <= Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (sign * val);
    }

    // Optimal: recursive digit parsing after skipping spaces and sign
    static int parseDigits(String s, int i, int sign, long acc) {
        if (i >= s.length() || !Character.isDigit(s.charAt(i))) {
            return (int) (sign * acc);
        }
        long next = acc * 10 + (s.charAt(i) - '0');
        if (sign * next >= Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (sign * next <= Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return parseDigits(s, i + 1, sign, next);
    }

    static int atoiRecursive(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int i = 0;
        int n = s.length();
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        if (i == n) {
            return 0;
        }
        int sign = 1;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }
        return parseDigits(s, i, sign, 0L);
    }

    public static void main(String[] args) {
        System.out.println(atoiIterative("   -42"));
        System.out.println(atoiRecursive("4193 with words"));
        System.out.println(atoiRecursive("91283472332"));
    }
}
