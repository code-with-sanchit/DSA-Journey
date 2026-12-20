/**
 * Problem: Return shortest palindrome formed by adding characters only in front of string s
 * Difficulty: Hard
 * Pattern: KMP LPS on s + '#' + reverse(s)
 * Approach: Check longest palindromic prefix directly as brute, or use KMP LPS to find it in O(N).
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

class ShortestPalindrome {

    // Brute: find largest prefix of s that is already a palindrome
    static boolean isPalPrefix(String s, int end) {
        int l = 0, r = end;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }

    static String shortestBrute(String s) {
        if (s == null || s.length() <= 1) return s == null ? "" : s;
        int end = s.length() - 1;
        while (end >= 0 && !isPalPrefix(s, end)) end--;
        String suffix = s.substring(end + 1);
        return new StringBuilder(suffix).reverse().append(s).toString();
    }

    // Optimal: LPS end of (s + '#' + reverse(s)) gives longest palindromic prefix
    static String shortestOptimal(String s) {
        if (s == null || s.length() <= 1) return s == null ? "" : s;
        String rev = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + rev;
        int[] lps = new int[combined.length()];
        for (int i = 1, len = 0; i < combined.length(); ) {
            if (combined.charAt(i) == combined.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        int palLen = lps[combined.length() - 1];
        String add = new StringBuilder(s.substring(palLen)).reverse().toString();
        return add + s;
    }

    public static void main(String[] args) {
        System.out.println(shortestBrute("aacecaaa"));
        System.out.println(shortestOptimal("abcd"));
        System.out.println(shortestOptimal("aba"));
    }
}
