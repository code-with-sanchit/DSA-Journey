/**
 * Problem: Minimum cuts needed so every substring of s is a palindrome
 * Difficulty: Hard
 * Pattern: Front Partition DP + Palindrome Table
 * Approach: Precompute palindrome table isPal[i][j], then compute min cuts backwards from n - 1.
 * TC: O(N^2)
 * SC: O(N^2)
 */

class PalindromePartitioningII {

    static int minCut(String s) {
        if (s == null || s.length() <= 1) return 0;
        int n = s.length();
        boolean[][] pal = new boolean[n][n];
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j) && (len <= 2 || pal[i + 1][j - 1])) pal[i][j] = true;
            }
        }
        int[] dp = new int[n + 1];
        dp[n] = -1;
        for (int i = n - 1; i >= 0; i--) {
            int best = n;
            for (int j = i; j < n; j++) {
                if (pal[i][j]) best = Math.min(best, 1 + dp[j + 1]);
            }
            dp[i] = best;
        }
        return dp[0];
    }

    public static void main(String[] args) {
        System.out.println(minCut("aab"));
        System.out.println(minCut("a"));
        System.out.println(minCut("ab"));
    }
}
