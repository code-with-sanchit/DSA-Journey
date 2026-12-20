/**
 * Problem: Find length of the longest palindromic subsequence of string s
 * Difficulty: Medium
 * Pattern: LCS Reduction
 * Approach: Longest palindromic subsequence equals LCS(s, reverse(s)).
 * TC: O(N^2)
 * SC: O(N)
 */

class LongestPalindromicSubsequence {

    static int lps(String s) {
        if (s == null || s.isEmpty()) return 0;
        String rev = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int[] prev = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == rev.charAt(j - 1)) cur[j] = 1 + prev[j - 1];
                else cur[j] = Math.max(prev[j], cur[j - 1]);
            }
            prev = cur;
        }
        return prev[n];
    }

    public static void main(String[] args) {
        System.out.println(lps("bbbab"));
        System.out.println(lps("cbbd"));
    }
}
