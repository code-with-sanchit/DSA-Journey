/**
 * Problem: Count good digit strings of length n modulo 1e9 + 7
 * Difficulty: Medium
 * Pattern: Modular Binary Exponentiation
 * Approach: Even positions allow 5 choices (0,2,4,6,8) and odd positions allow 4 choices (2,3,5,7).
 * TC: O(n) brute, O(log n) optimal
 * SC: O(1)
 */

class CountGoodNumbers {

    static final long MOD = 1_000_000_007L;

    // Brute: multiply position choices one by one
    static int countBrute(long n) {
        if (n <= 0) {
            return 0;
        }
        long ans = 1;
        for (long i = 0; i < n; i++) {
            ans = (ans * ((i % 2 == 0) ? 5 : 4)) % MOD;
        }
        return (int) ans;
    }

    // Optimal: fast modular exponentiation for 5^even * 4^odd
    static long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }

    static int countOptimal(long n) {
        if (n <= 0) {
            return 0;
        }
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;
        return (int) ((modPow(5, evenCount) * modPow(4, oddCount)) % MOD);
    }

    public static void main(String[] args) {
        System.out.println("n=1 brute: " + countBrute(1));
        System.out.println("n=4 opt: " + countOptimal(4));
        System.out.println("n=50 opt: " + countOptimal(50));
    }
}
