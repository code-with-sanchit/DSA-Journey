/**
 * Problem: Find all starting indices where pattern occurs in text using Rabin-Karp
 * Difficulty: Hard
 * Pattern: Rolling Hash Pattern Matching
 * Approach: Naive character match as brute, or slide a rolling hash verifying exact match on hash collision.
 * TC: O(N * M) brute/worst, O(N + M) average optimal
 * SC: O(1) extra
 */

import java.util.ArrayList;
import java.util.List;

class RabinKarp {

    // Brute: compare pattern at every shift
    static List<Integer> searchBrute(String text, String pat) {
        List<Integer> res = new ArrayList<>();
        if (text == null || pat == null || pat.isEmpty() || pat.length() > text.length()) return res;
        int n = text.length(), m = pat.length();
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && text.charAt(i + j) == pat.charAt(j)) j++;
            if (j == m) res.add(i);
        }
        return res;
    }

    // Optimal average: rolling hash filters non-matching windows in O(1)
    static List<Integer> searchRabinKarp(String text, String pat) {
        List<Integer> res = new ArrayList<>();
        if (text == null || pat == null || pat.isEmpty() || pat.length() > text.length()) return res;
        int n = text.length(), m = pat.length();
        long base = 256L, mod = 1_000_000_007L;
        long h = 1;
        for (int i = 0; i < m - 1; i++) h = (h * base) % mod;
        long pHash = 0, tHash = 0;
        for (int i = 0; i < m; i++) {
            pHash = (pHash * base + pat.charAt(i)) % mod;
            tHash = (tHash * base + text.charAt(i)) % mod;
        }
        for (int i = 0; i <= n - m; i++) {
            if (pHash == tHash && text.regionMatches(i, pat, 0, m)) {
                res.add(i);
            }
            if (i < n - m) {
                tHash = ((tHash - text.charAt(i) * h) % mod + mod) % mod;
                tHash = (tHash * base + text.charAt(i + m)) % mod;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(searchBrute("ababcabcabababd", "ababd"));
        System.out.println(searchRabinKarp("aaaaa", "aa"));
        System.out.println(searchRabinKarp("hello world", "xyz"));
    }
}
