/**
 * Problem: Minimum scalar multiplications to multiply chain of matrices (top-down memoization)
 * Difficulty: Hard
 * Pattern: Partition DP (Memoization)
 * Approach: Try every split point k between [i..j] adding cost arr[i-1] * arr[k] * arr[j].
 * TC: O(N^3)
 * SC: O(N^2)
 */

import java.util.Arrays;

class MatrixChainMultiplication {

    static int solve(int[] arr, int i, int j, int[][] dp) {
        if (i == j) return 0;
        if (dp[i][j] != -1) return dp[i][j];
        int best = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int cost = arr[i - 1] * arr[k] * arr[j]
                    + solve(arr, i, k, dp) + solve(arr, k + 1, j, dp);
            best = Math.min(best, cost);
        }
        return dp[i][j] = best;
    }

    static int matrixMultiplication(int[] arr) {
        if (arr == null || arr.length < 3) return 0;
        int n = arr.length;
        int[][] dp = new int[n][n];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(arr, 1, n - 1, dp);
    }

    public static void main(String[] args) {
        System.out.println(matrixMultiplication(new int[]{10, 20, 30, 40, 50}));
        System.out.println(matrixMultiplication(new int[]{40, 20, 30, 10, 30}));
    }
}
