/**
 * Problem: Check whether a number is prime
 * Difficulty: Easy
 * Pattern: Trial Division / Recursion
 * Approach: Check divisors up to n - 1, then shrink bound to sqrt(n) recursively and iteratively.
 * TC: O(N) brute, O(sqrt(N)) better/optimal
 * SC: O(1) brute/optimal, O(sqrt(N)) better
 */

class PrimeNumbers {

    // Brute: test every divisor from 2 to n - 1
    static boolean isPrimeBrute(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
