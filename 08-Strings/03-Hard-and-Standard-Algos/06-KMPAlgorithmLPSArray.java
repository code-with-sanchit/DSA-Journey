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
}
