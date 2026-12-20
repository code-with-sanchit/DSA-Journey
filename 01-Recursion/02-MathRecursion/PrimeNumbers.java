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

    // Better: recursive check up to sqrt(n)
    static boolean checkDivisor(int n, int d) {
        if ((long) d * d > n) {
            return true;
        }
        if (n % d == 0) {
            return false;
        }
        return checkDivisor(n, d + 1);
    }

    static boolean isPrimeRecursive(int n) {
        if (n <= 1) {
            return false;
        }
        return checkDivisor(n, 2);
    }

    // Optimal: iterative loop up to sqrt(n)
    static boolean isPrimeOptimal(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("29 brute: " + isPrimeBrute(29));
        System.out.println("15 rec: " + isPrimeRecursive(15));
        System.out.println("97 opt: " + isPrimeOptimal(97));
    }
}
