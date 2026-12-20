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

    // Optimal: last entry of LPS array is the longest happy prefix length
    static String happyOptimal(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        int[] lps = new int[n];
        for (int i = 1, len = 0; i < n; ) {
            if (s.charAt(i) == s.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return s.substring(0, lps[n - 1]);
    }

    public static void main(String[] args) {
        System.out.println(happyBrute("level"));
        System.out.println(happyOptimal("ababab"));
        System.out.println(happyOptimal("abc"));
    }
}
