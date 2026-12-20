/**
 * Problem: Determine whether an integer is prime
 * Difficulty: Easy
 * Pattern: Sqrt Trial Division
 * Approach: Check 2..n-1 as brute, or check 2..sqrt(n) as optimal.
 * TC: O(N) brute, O(sqrt(N)) optimal
 * SC: O(1)
 */

class CheckForPrime {

    // Brute: try every divisor up to n - 1
    static boolean isPrimeBrute(int n) {
        if (n <= 1) return false;
        for (int i = 2; i < n; i++) if (n % i == 0) return false;
        return true;
    }
}
