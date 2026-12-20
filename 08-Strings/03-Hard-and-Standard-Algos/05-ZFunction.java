/**
 * Problem: Compute Z-array and find all occurrences of pattern in text using the Z-algorithm
 * Difficulty: Hard
 * Pattern: Z-Box Prefix Matching
 * Approach: Compare suffix against prefix from scratch as brute, or reuse [l, r] Z-box window as optimal.
 * TC: O(N^2) brute, O(N + M) optimal
 * SC: O(N + M)
 */

import java.util.ArrayList;
import java.util.List;

class ZFunction {

    // Brute: compute z[i] by direct character comparison
    static int[] zBrute(String s) {
        int n = s.length();
        int[] z = new int[n];
        for (int i = 1; i < n; i++) {
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
        }
        return z;
    }

    // Optimal: Z-box [l..r] avoids re-matching known prefix characters
    static int[] zOptimal(String s) {
        int n = s.length();
        int[] z = new int[n];
        int l = 0, r = 0;
        for (int i = 1; i < n; i++) {
            if (i <= r) z[i] = Math.min(r - i + 1, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
        }
        return z;
    }

    static List<Integer> findMatches(String text, String pat) {
        List<Integer> res = new ArrayList<>();
        if (text == null || pat == null || pat.isEmpty() || pat.length() > text.length()) return res;
        String combined = pat + "$" + text;
        int[] z = zOptimal(combined);
        int m = pat.length();
        for (int i = m + 1; i < combined.length(); i++) {
            if (z[i] == m) res.add(i - m - 1);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(zBrute("aabxaab")[4]);
        System.out.println(findMatches("ababcabcabababd", "ab"));
        System.out.println(findMatches("aaaaa", "aaa"));
    }
}
