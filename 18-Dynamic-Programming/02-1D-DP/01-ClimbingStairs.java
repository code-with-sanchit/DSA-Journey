/**
 * Problem: Count distinct ways to climb N stairs taking 1 or 2 steps at a time
 * Difficulty: Easy
 * Pattern: 1D DP (Fibonacci Recurrence)
 * Approach: Plain recursion as brute, DP array as better, two rolling variables as optimal.
 * TC: O(2^N) brute, O(N) better/optimal
 * SC: O(N) brute/better, O(1) optimal
 */

class ClimbingStairs {

    // Brute: recursive ways(n-1) + ways(n-2)
    static int climbBrute(int n) {
        if (n <= 1) return 1;
        return climbBrute(n - 1) + climbBrute(n - 2);
    }
}
