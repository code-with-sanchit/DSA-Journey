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

    // Optimal: prefix polynomial hash gives O(1) substring hash
    static long[] buildPrefixHash(String s) {
        int n = s.length();
        long[] h = new long[n + 1];
        for (int i = 0; i < n; i++) {
            h[i + 1] = (h[i] * BASE + (s.charAt(i) - 'a' + 1)) % MOD;
        }
        return h;
    }

    static long[] buildPowers(int n) {
        long[] p = new long[n + 1];
        p[0] = 1;
        for (int i = 1; i <= n; i++) p[i] = (p[i - 1] * BASE) % MOD;
        return p;
    }

    static long subHash(long[] h, long[] p, int l, int r) {
        long val = (h[r + 1] - h[l] * p[r - l + 1]) % MOD;
        return (val + MOD) % MOD;
    }

    public static void main(String[] args) {
        String s = "abacabac";
        long[] h = buildPrefixHash(s);
        long[] p = buildPowers(s.length());
        System.out.println(equalBrute(s, 0, 3, 4, 7));
        System.out.println(subHash(h, p, 0, 3) == subHash(h, p, 4, 7));
        System.out.println(subHash(h, p, 0, 2) == subHash(h, p, 1, 3));
    }
}
