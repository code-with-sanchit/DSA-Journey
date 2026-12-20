/**
 * Problem: Match string s against wildcard pattern p ('?' matches single char, '*' matches any sequence)
 * Difficulty: Hard
 * Pattern: 2D Rolling Boolean DP
 * Approach: Match char or '?' from diagonal; '*' takes OR of empty match (prev[j]) and consume char (cur[j-1]).
 * TC: O(M * N)
 * SC: O(N)
 */

class WildcardMatching {

    static boolean isMatch(String s, String p) {
        int m = p.length(), n = s.length();
        boolean[] prev = new boolean[n + 1];
        prev[0] = true;
        for (int i = 1; i <= m; i++) {
            boolean[] cur = new boolean[n + 1];
            char pc = p.charAt(i - 1);
            cur[0] = (pc == '*') && prev[0];
            for (int j = 1; j <= n; j++) {
                if (pc == '?' || pc == s.charAt(j - 1)) {
                    cur[j] = prev[j - 1];
                } else if (pc == '*') {
                    cur[j] = prev[j] || cur[j - 1];
                }
            }
            prev = cur;
        }
        return prev[n];
    }

    public static void main(String[] args) {
        System.out.println(isMatch("aa", "*"));
        System.out.println(isMatch("cb", "?a"));
        System.out.println(isMatch("adceb", "*a*b"));
    }
}
