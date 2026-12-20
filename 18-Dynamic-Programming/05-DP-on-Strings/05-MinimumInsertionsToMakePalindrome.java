/**
 * Problem: Minimum insertions needed to turn string s into a palindrome
 * Difficulty: Hard
 * Pattern: LCS / LPS Reduction
 * Approach: Answer is s.length() - LPS(s).
 * TC: O(N^2)
 * SC: O(N)
 */

class MinimumInsertionsToMakePalindrome {

    static int minInsertions(String s) {
        if (s == null || s.length() <= 1) return 0;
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
        return n - prev[n];
    }

    public static void main(String[] args) {
        System.out.println(minInsertions("mbadm"));
        System.out.println(minInsertions("leetcode"));
        System.out.println(minInsertions("zzazz"));
    }
}
