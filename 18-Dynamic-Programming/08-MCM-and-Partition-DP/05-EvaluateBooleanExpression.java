/**
 * Problem: Count ways to parenthesize a boolean expression (&, |, ^) to evaluate to True mod 1003
 * Difficulty: Hard
 * Pattern: 3D Interval DP
 * Approach: Memoize dp[i][j][isTrue] splitting at every operator index k between operands.
 * TC: O(N^3)
 * SC: O(N^2)
 */

import java.util.Arrays;

class EvaluateBooleanExpression {

    static final int MOD = 1003;

    static int solve(String s, int i, int j, int isTrue, int[][][] dp) {
        if (i > j) return 0;
        if (i == j) {
            if (isTrue == 1) return (s.charAt(i) == 'T') ? 1 : 0;
            return (s.charAt(i) == 'F') ? 1 : 0;
        }
        if (dp[i][j][isTrue] != -1) return dp[i][j][isTrue];
        long ways = 0;
        for (int k = i + 1; k < j; k += 2) {
            long lt = solve(s, i, k - 1, 1, dp), lf = solve(s, i, k - 1, 0, dp);
            long rt = solve(s, k + 1, j, 1, dp), rf = solve(s, k + 1, j, 0, dp);
            char op = s.charAt(k);
            if (op == '&') {
                ways += (isTrue == 1) ? lt * rt : (lf * rt + lt * rf + lf * rf);
            } else if (op == '|') {
                ways += (isTrue == 1) ? (lt * rt + lt * rf + lf * rt) : lf * rf;
            } else {
                ways += (isTrue == 1) ? (lt * rf + lf * rt) : (lt * rt + lf * rf);
            }
            ways %= MOD;
        }
        return dp[i][j][isTrue] = (int) ways;
    }

    static int countWays(String exp) {
        if (exp == null || exp.isEmpty()) return 0;
        int n = exp.length();
        int[][][] dp = new int[n][n][2];
        for (int[][] mat : dp) for (int[] row : mat) Arrays.fill(row, -1);
        return solve(exp, 0, n - 1, 1, dp);
    }

    public static void main(String[] args) {
        System.out.println(countWays("T|T&F^T"));
        System.out.println(countWays("T^F|F"));
    }
}
