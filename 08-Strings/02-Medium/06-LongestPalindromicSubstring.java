/**
 * Problem: Find the longest palindromic substring in a given string
 * Difficulty: Medium
 * Pattern: Expand Around Center
 * Approach: Check every substring as brute, or expand around each odd and even center as optimal.
 * TC: O(N^3) brute, O(N^2) optimal
 * SC: O(1)
 */

class LongestPalindromicSubstring {

    // Brute: check every substring [i..j] for palindrome property
    static boolean isPal(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }

    static String longestBrute(String s) {
        if (s == null || s.isEmpty()) return "";
        int bestL = 0, bestLen = 1;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                if (j - i + 1 > bestLen && isPal(s, i, j)) {
                    bestL = i;
                    bestLen = j - i + 1;
                }
            }
        }
        return s.substring(bestL, bestL + bestLen);
    }
}
