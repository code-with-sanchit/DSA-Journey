/**
 * Problem: Compute full prime factorization (with multiplicity) using Smallest Prime Factor sieve
 * Difficulty: Medium
 * Pattern: SPF Sieve
 * Approach: Precompute smallest prime factor spf[x] for all x <= N, then divide repeatedly by spf[x].
 * TC: O(N log log N) build, O(log x) per query
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;

class PrimeFactorisation {

    static int[] buildSPF(int maxN) {
        int[] spf = new int[maxN + 1];
        for (int i = 0; i <= maxN; i++) spf[i] = i;
        for (int i = 2; (long) i * i <= maxN; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= maxN; j += i) {
                    if (spf[j] == j) spf[j] = i;
                }
            }
        }
        return spf;
    }

    static List<Integer> factorize(int n, int[] spf) {
        List<Integer> res = new ArrayList<>();
        while (n > 1) {
            res.add(spf[n]);
            n /= spf[n];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] spf = buildSPF(1000);
        System.out.println(factorize(360, spf));
        System.out.println(factorize(97, spf));
        System.out.println(factorize(1224 > 1000 ? 120 : 122, spf));
    }
}
