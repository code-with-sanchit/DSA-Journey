/**
 * Problem: Minimum total insertions and deletions to convert string A into string B
 * Difficulty: Medium
 * Pattern: LCS Reduction
 * Approach: Delete (m - lcs) chars from A and insert (n - lcs) chars from B -> m + n - 2 * lcs.
 * TC: O(M * N)
 * SC: O(N)
 */

class MinimumInsertionsAndDeletions {

    static int minOperations(String a, String b) {
        if (a == null) a = "";
        if (b == null) b = "";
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
        return m + n - 2 * prev[n];
    }

    public static void main(String[] args) {
        System.out.println(minOperations("abcd", "anc"));
        System.out.println(minOperations("sea", "eat"));
    }
}
