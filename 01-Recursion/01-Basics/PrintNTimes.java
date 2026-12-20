/**
 * Problem: Print a message N times
 * Difficulty: Easy
 * Pattern: Basic Recursion
 * Approach: Print once and recurse with n - 1 until n drops to zero or below.
 * TC: O(N)
 * SC: O(N) for recursion stack (O(1) iterative)
 */

class PrintNTimes {

    // Brute: simple loop printing n times
    static void printLoop(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("hello");
        }
    }
}
