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

    // Optimal: constant-space bottom-up DP
    static int climbOptimal(int n) {
        if (n < 0) return 0;
        if (n <= 1) return 1;
        int prev2 = 1, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(climbBrute(4));
        System.out.println(climbOptimal(5));
        System.out.println(climbOptimal(10));
    }
}
