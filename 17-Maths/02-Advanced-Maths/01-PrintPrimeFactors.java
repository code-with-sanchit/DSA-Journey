/**
 * Problem: Return unique prime factors of N
 * Difficulty: Easy
 * Pattern: Sqrt Factorization
 * Approach: Divide out each factor i <= sqrt(n) completely; if remaining n > 1, it is prime.
 * TC: O(sqrt(N))
 * SC: O(log N) for output
 */

import java.util.ArrayList;
import java.util.List;

class PrintPrimeFactors {

    static List<Integer> uniquePrimeFactors(int n) {
        List<Integer> res = new ArrayList<>();
        if (n <= 1) return res;
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                res.add(i);
                while (n % i == 0) n /= i;
            }
        }
        if (n > 1) res.add(n);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(uniquePrimeFactors(780));
        System.out.println(uniquePrimeFactors(37));
        System.out.println(uniquePrimeFactors(100));
    }
}
