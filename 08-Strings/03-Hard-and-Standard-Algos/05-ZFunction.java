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
}
