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
}
