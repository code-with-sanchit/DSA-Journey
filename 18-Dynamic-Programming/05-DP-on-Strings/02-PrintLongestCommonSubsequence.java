/**
 * Problem: Reconstruct one longest common subsequence string from two strings
 * Difficulty: Medium
 * Pattern: 2D DP Table Backtracking
 * Approach: Fill full LCS DP table, then walk backward from (m, n) collecting matched characters.
 * TC: O(M * N)
 * SC: O(M * N)
 */

class PrintLongestCommonSubsequence {

    static String printLCS(String a, String b) {
        if (a == null || b == null || a.isEmpty() || b.isEmpty()) return "";
        int m = a.length(), n = b.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                sb.append(a.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(printLCS("abcde", "bdgek"));
        System.out.println(printLCS("AGGTAB", "GXTXAYB"));
    }
}
