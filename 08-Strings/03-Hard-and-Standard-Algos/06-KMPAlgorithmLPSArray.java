/**
 * Problem: Build LPS array and find all occurrences of pattern in text using KMP
 * Difficulty: Hard
 * Pattern: KMP Prefix Function
 * Approach: Compute longest proper prefix-suffix (LPS) array once, then scan text without backtracking index i.
 * TC: O(N + M)
 * SC: O(M)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class KMPAlgorithmLPSArray {

    // Build Longest Proper Prefix which is also Suffix (LPS) array
    static int[] buildLPS(String pat) {
        int m = pat.length();
        int[] lps = new int[m];
        int len = 0, i = 1;
        while (i < m) {
            if (pat.charAt(i) == pat.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    // Optimal KMP search never moves text pointer i backwards
    static List<Integer> kmpSearch(String text, String pat) {
        List<Integer> res = new ArrayList<>();
        if (text == null || pat == null || pat.isEmpty() || pat.length() > text.length()) return res;
        int[] lps = buildLPS(pat);
        int i = 0, j = 0;
        while (i < text.length()) {
            if (text.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
                if (j == pat.length()) {
                    res.add(i - j);
                    j = lps[j - 1];
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(buildLPS("ababcabab")));
        System.out.println(kmpSearch("abxabcabcaby", "abcaby"));
        System.out.println(kmpSearch("aaaaa", "aa"));
    }
}
