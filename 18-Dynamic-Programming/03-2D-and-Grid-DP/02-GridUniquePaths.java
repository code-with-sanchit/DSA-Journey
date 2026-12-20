/**
 * Problem: Count unique paths from (0,0) to (m-1,n-1) moving only right or down
 * Difficulty: Medium
 * Pattern: Grid DP / Combinatorics
 * Approach: 1D DP row as better, or binomial coefficient C(m+n-2, min(m-1,n-1)) as optimal.
 * TC: O(M * N) better, O(min(M, N)) optimal
 * SC: O(N) better, O(1) optimal
 */

import java.util.Arrays;

class GridUniquePaths {

    // Better: 1D bottom-up DP row
    static int uniquePathsDP(int m, int n) {
        if (m <= 0 || n <= 0) return 0;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) dp[c] += dp[c - 1];
        }
        return dp[n - 1];
    }

    // Optimal: combinatorics C(m + n - 2, m - 1)
    static int uniquePathsComb(int m, int n) {
        if (m <= 0 || n <= 0) return 0;
        int total = m + n - 2;
        int r = Math.min(m - 1, n - 1);
        long res = 1;
        for (int i = 1; i <= r; i++) {
            res = res * (total - r + i) / i;
        }
        return (int) res;
    }

    public static void main(String[] args) {
        System.out.println(uniquePathsDP(3, 7));
        System.out.println(uniquePathsComb(3, 2));
        System.out.println(uniquePathsComb(10, 10));
    }
}
