/**
 * Problem: Print numbers from 1 to N
 * Difficulty: Easy
 * Pattern: Head Recursion / Backtracking
 * Approach: Recurse down to zero first, then print while unwinding so numbers appear ascending.
 * TC: O(N)
 * SC: O(N) for recursion stack (O(1) iterative)
 */

class PrintNumbers1ToN {

    // Brute: simple forward loop
    static void printLoop(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Optimal: recurse first then print on the way back
    static void printRecursive(int n) {
        if (n <= 0) {
            return;
        }
        printRecursive(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        printLoop(5);
        printRecursive(5);
        System.out.println();
        printRecursive(1);
        System.out.println();
    }
}
