/**
 * Problem: Find GCD of two positive integers
 * Difficulty: Easy
 * Pattern: Euclidean Algorithm
 * Approach: Start from brute divisor scan, then recursive and iterative modulo reduction.
 * TC: O(min(a,b)) brute, O(log min(a,b)) better/optimal
 * SC: O(1) brute/optimal, O(log min(a,b)) better
 */

class GCDUsingRecursion {

    // Brute: check divisors from min down to 1
    static int gcdBrute(int a, int b) {
        if (a <= 0 || b <= 0) {
            return -1;
        }
        int limit = Math.min(a, b);
        for (int i = limit; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                return i;
            }
        }
        return 1;
    }

    // Better: recursive Euclidean algorithm
    static int gcdRecursive(int a, int b) {
        if (a < 0 || b < 0) {
            return -1;
        }
        if (b == 0) {
            return a;
        }
        return gcdRecursive(b, a % b);
    }

    // Optimal: iterative Euclidean loop with O(1) space
    static int gcdIterative(int a, int b) {
        if (a < 0 || b < 0) {
            return -1;
        }
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(gcdBrute(20, 8));
        System.out.println(gcdRecursive(48, 18));
        System.out.println(gcdIterative(101, 10));
    }
}
