/**
 * Problem: Find length of the longest common subsequence of two strings
 * Difficulty: Medium
 * Pattern: 2D String DP
 * Approach: Plain recursion as brute, 2D tabulation as better, rolling 1D row as optimal space.
 * TC: O(2^(M+N)) brute, O(M * N) better/optimal
 * SC: O(M * N) better, O(N) optimal
 */

class LongestCommonSubsequence {

    // Brute: recursive match/skip
    static int lcsRec(String a, String b, int i, int j) {
        if (i < 0 || j < 0) return 0;
        if (a.charAt(i) == b.charAt(j)) return 1 + lcsRec(a, b, i - 1, j - 1);
        return Math.max(lcsRec(a, b, i - 1, j), lcsRec(a, b, i, j - 1));
    }

    // Optimal: row-rolling 1D DP
    static int lcsOptimal(String a, String b) {
        if (a == null || b == null || a.isEmpty() || b.isEmpty()) return 0;
        int m = a.length(), n = b.length();
        int[] prev = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) cur[j] = 1 + prev[j - 1];
                else cur[j] = Math.max(prev[j], cur[j - 1]);
            }
            prev = cur;
        }
        return prev[n];
    }

    public static void main(String[] args) {
        System.out.println(lcsRec("abcde", "ace", 4, 2));
        System.out.println(lcsOptimal("abcde", "ace"));
        System.out.println(lcsOptimal("abc", "def"));
    }
}
