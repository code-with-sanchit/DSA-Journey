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

    // Optimal: recursion with base case stopping at zero
    static void printRecursive(int n) {
        if (n <= 0) {
            return;
        }
        System.out.println("hello");
        printRecursive(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("loop n=3:");
        printLoop(3);
        System.out.println("recursive n=3:");
        printRecursive(3);
        System.out.println("recursive n=0:");
        printRecursive(0);
    }
}
