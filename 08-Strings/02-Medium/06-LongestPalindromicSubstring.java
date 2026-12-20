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

    // Optimal: expand outward from every single and double character center
    static int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }

    static String longestOptimal(String s) {
        if (s == null || s.isEmpty()) return "";
        int start = 0, maxLen = 1;
        for (int i = 0; i < s.length(); i++) {
            int len = Math.max(expand(s, i, i), expand(s, i, i + 1));
            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {
        System.out.println(longestBrute("babad"));
        System.out.println(longestOptimal("cbbd"));
        System.out.println(longestOptimal("racecar"));
    }
}
