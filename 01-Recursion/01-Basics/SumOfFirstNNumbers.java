/**
 * Problem: Sum of first N natural numbers
 * Difficulty: Easy
 * Pattern: Recursion / Math Formula
 * Approach: Sum iteratively, recursively, or directly with n * (n + 1) / 2.
 * TC: O(N) brute/better, O(1) optimal
 * SC: O(1) brute/optimal, O(N) recursive
 */

class SumOfFirstNNumbers {

    // Brute: add numbers one by one in a loop
    static long sumLoop(int n) {
        if (n <= 0) {
            return 0;
        }
        long total = 0;
        for (int i = 1; i <= n; i++) {
            total += i;
        }
        return total;
    }

    // Better: recursive definition sum(n) = n + sum(n - 1)
    static long sumRecursive(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumRecursive(n - 1);
    }

    // Optimal: closed form formula
    static long sumFormula(int n) {
        if (n <= 0) {
            return 0;
        }
        return (long) n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        System.out.println(sumLoop(5));
        System.out.println(sumRecursive(5));
        System.out.println(sumFormula(10));
    }
}
