/**
 * Problem: Compute factorial of N
 * Difficulty: Easy
 * Pattern: Basic Recursion / Iteration
 * Approach: Multiply integers from 2 to N iteratively or via n * factorial(n - 1).
 * TC: O(N)
 * SC: O(N) recursive, O(1) iterative
 */

class FactorialofN {

    // Brute: recursive factorial (returns -1 for negative input)
    static long factorialRecursive(int n) {
        if (n < 0) {
            return -1;
        }
        if (n <= 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    // Optimal: iterative loop uses constant space
    static long factorialIterative(int n) {
        if (n < 0) {
            return -1;
        }
        long res = 1;
        for (int i = 2; i <= n; i++) {
            res *= i;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println("5! rec: " + factorialRecursive(5));
        System.out.println("6! iter: " + factorialIterative(6));
        System.out.println("-2! iter: " + factorialIterative(-2));
    }
}
