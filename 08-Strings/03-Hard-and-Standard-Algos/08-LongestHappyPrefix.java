/**
 * Problem: Find the longest non-empty proper prefix that is also a suffix of string s
 * Difficulty: Hard
 * Pattern: KMP LPS Array
 * Approach: Check prefix==suffix lengths as brute, or return prefix of length lps[n-1] as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

class LongestHappyPrefix {

    // Brute: test every proper prefix length from n - 1 down to 1
    static String happyBrute(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        for (int len = n - 1; len >= 1; len--) {
            if (s.substring(0, len).equals(s.substring(n - len))) {
                return s.substring(0, len);
            }
        }
        return "";
    }
}
