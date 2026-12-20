/**
 * Problem: Compute polynomial rolling hash and answer substring equality queries
 * Difficulty: Medium
 * Pattern: Rolling String Hash
 * Approach: Compare substrings directly as brute, or precompute prefix hashes + powers for O(1) slice hash.
 * TC: O(L) brute per query, O(N) build + O(1) per query optimal
 * SC: O(N)
 */

class HashingInStringsTheory {

    static final long BASE = 31L;
    static final long MOD = 1_000_000_007L;

    // Brute: compare characters directly
    static boolean equalBrute(String s, int l1, int r1, int l2, int r2) {
        if (r1 - l1 != r2 - l2) return false;
        for (int i = 0; i <= r1 - l1; i++) {
            if (s.charAt(l1 + i) != s.charAt(l2 + i)) return false;
        }
        return true;
    }
}
