/**
 * Problem: Return shortest common supersequence string containing both str1 and str2 as subsequences
 * Difficulty: Hard
 * Pattern: LCS Table Backtracking
 * Approach: Fill LCS table and walk backwards emitting unmatched chars plus single copy of matched chars.
 * TC: O(M * N)
 * SC: O(M * N)
 */

class ShortestCommonSupersequence {

    static String scs(String a, String b) {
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
                i--; j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                sb.append(a.charAt(i - 1));
                i--;
            } else {
                sb.append(b.charAt(j - 1));
                j--;
            }
        }
        while (i > 0) sb.append(a.charAt(--i));
        while (j > 0) sb.append(b.charAt(--j));
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(scs("abac", "cab"));
        System.out.println(scs("brute", "groot"));
    }
}
