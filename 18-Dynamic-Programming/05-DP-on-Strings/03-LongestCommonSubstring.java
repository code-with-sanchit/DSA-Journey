/**
 * Problem: Find length of the longest contiguous common substring between two strings
 * Difficulty: Medium
 * Pattern: Rolling 1D String DP
 * Approach: Extend diagonal on char match and reset to 0 on mismatch; track max across all cells.
 * TC: O(M * N)
 * SC: O(N)
 */

class LongestCommonSubstring {

    static int longestCommonSubstring(String a, String b) {
        if (a == null || b == null || a.isEmpty() || b.isEmpty()) return 0;
        int m = a.length(), n = b.length(), best = 0;
        int[] prev = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    cur[j] = 1 + prev[j - 1];
                    best = Math.max(best, cur[j]);
                }
            }
            prev = cur;
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubstring("abcjklp", "acjkp"));
        System.out.println(longestCommonSubstring("wasdijkl", "wsdjkl"));
    }
}
