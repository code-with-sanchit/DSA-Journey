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
}
