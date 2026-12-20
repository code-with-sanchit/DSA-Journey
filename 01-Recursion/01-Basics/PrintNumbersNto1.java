/**
 * Problem: Print numbers from N down to 1
 * Difficulty: Easy
 * Pattern: Tail Recursion
 * Approach: Print the current value first and then recurse on n - 1.
 * TC: O(N)
 * SC: O(N) for recursion stack (O(1) iterative)
 */

class PrintNumbersNto1 {

    // Brute: countdown loop
    static void printLoop(int n) {
        for (int i = n; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Optimal: print before making the recursive call
    static void printRecursive(int n) {
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        printRecursive(n - 1);
    }

    public static void main(String[] args) {
        printLoop(5);
        printRecursive(5);
        System.out.println();
        printRecursive(0);
        System.out.println();
    }
}
