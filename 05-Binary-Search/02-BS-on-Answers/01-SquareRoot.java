/**
 * Problem: Find the floor of the square root of a non-negative integer N
 * Difficulty: Easy
 * Pattern: Binary Search on Answer
 * Approach: Linear scan checking i * i <= n as brute, or binary search over [0..n] using long multiplication.
 * TC: O(sqrt(N)) brute, O(log N) optimal
 * SC: O(1)
 */

class SquareRoot {

    // Brute: try integers starting from 0
    static int sqrtBrute(int n) {
        if (n < 0) {
            return -1;
        }
        int ans = 0;
        for (long i = 0; i * i <= n; i++) {
            ans = (int) i;
        }
        return ans;
    }
}
