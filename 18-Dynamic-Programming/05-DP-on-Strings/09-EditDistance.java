/**
 * Problem: Minimum insert, delete, and replace edits to transform word1 into word2
 * Difficulty: Medium
 * Pattern: Rolling 1D Levenshtein DP
 * Approach: On match copy diagonal; on mismatch take 1 + min(insert, delete, replace).
 * TC: O(M * N)
 * SC: O(N)
 */

class EditDistance {

    static int minDistance(String a, String b) {
        int m = a.length(), n = b.length();
        int[] prev = new int[n + 1];
        for (int j = 0; j <= n; j++) prev[j] = j;
        for (int i = 1; i <= m; i++) {
            int[] cur = new int[n + 1];
            cur[0] = i;
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    cur[j] = prev[j - 1];
                } else {
                    cur[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], cur[j - 1]));
                }
            }
            prev = cur;
        }
        return prev[n];
    }

    public static void main(String[] args) {
        System.out.println(minDistance("horse", "ros"));
        System.out.println(minDistance("intention", "execution"));
    }
}
