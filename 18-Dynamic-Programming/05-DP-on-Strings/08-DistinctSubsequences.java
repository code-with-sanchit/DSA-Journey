/**
 * Problem: Count distinct subsequences of s that equal t
 * Difficulty: Hard
 * Pattern: 1D Backward String DP
 * Approach: Update dp[j] += dp[j - 1] backward on char match so same char in s is used once per step.
 * TC: O(M * N)
 * SC: O(N)
 */

class DistinctSubsequences {

    static int numDistinct(String s, String t) {
        if (s == null || t == null) return 0;
        int m = s.length(), n = t.length();
        long[] dp = new long[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = n; j >= 1; j--) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return (int) dp[n];
    }

    public static void main(String[] args) {
        System.out.println(numDistinct("rabbbit", "rabbit"));
        System.out.println(numDistinct("babgbag", "bag"));
    }
}
