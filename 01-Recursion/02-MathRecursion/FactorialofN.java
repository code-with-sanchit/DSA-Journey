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
}
