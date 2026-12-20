/**
 * Problem: Find the greatest common divisor (HCF) of two non-negative integers
 * Difficulty: Easy
 * Pattern: Euclidean Algorithm
 * Approach: Check divisors down from min(a,b) as brute, or use iterative Euclidean modulo loop as optimal.
 * TC: O(min(a,b)) brute, O(log min(a,b)) optimal
 * SC: O(1)
 */

class GCDOfTwoNumbers {

    // Brute: scan downward from min(a, b)
    static int gcdBrute(int a, int b) {
        if (a < 0 || b < 0) return -1;
        if (a == 0) return b;
        if (b == 0) return a;
        for (int i = Math.min(a, b); i >= 1; i--) {
            if (a % i == 0 && b % i == 0) return i;
        }
        return 1;
    }

    // Optimal: iterative Euclidean algorithm
    static int gcdOptimal(int a, int b) {
        if (a < 0 || b < 0) return -1;
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(gcdBrute(20, 15));
        System.out.println(gcdOptimal(52, 10));
        System.out.println(gcdOptimal(0, 7));
    }
}
