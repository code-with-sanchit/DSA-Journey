/**
 * Problem: Count prime numbers strictly less than N (or within [L, R]) using Sieve of Eratosthenes
 * Difficulty: Medium
 * Pattern: Sieve of Eratosthenes + Prefix Sums
 * Approach: Check each integer for primality as brute, or precompute boolean sieve + prefix counts as optimal.
 * TC: O(R sqrt(R)) brute, O(R log log R) optimal
 * SC: O(R)
 */

import java.util.Arrays;

class CountPrimesInRange {

    static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; (long) i * i <= x; i++) if (x % i == 0) return false;
        return true;
    }

    // Brute: check each integer individually in [l..r]
    static int countBrute(int l, int r) {
        if (r < 2 || l > r) return 0;
        int cnt = 0;
        for (int i = Math.max(2, l); i <= r; i++) if (isPrime(i)) cnt++;
        return cnt;
    }
}
