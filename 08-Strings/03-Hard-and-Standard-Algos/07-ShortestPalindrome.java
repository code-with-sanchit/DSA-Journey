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
}
