/**
 * Problem: Find minimum falling path sum from top row to bottom row (steps down-left, down, down-right)
 * Difficulty: Medium
 * Pattern: Row-Rolling 2D DP
 * Approach: Transition each row from the min of up to 3 adjacent columns in the previous row.
 * TC: O(N^2)
 * SC: O(N)
 */

class FallingPathSum {

    static int minFallingPathSum(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return 0;
        int n = mat.length, m = mat[0].length;
        int[] prev = mat[0].clone();
        for (int r = 1; r < n; r++) {
            int[] cur = new int[m];
            for (int c = 0; c < m; c++) {
                int best = prev[c];
                if (c > 0) best = Math.min(best, prev[c - 1]);
                if (c + 1 < m) best = Math.min(best, prev[c + 1]);
                cur[c] = mat[r][c] + best;
            }
            prev = cur;
        }
        int ans = prev[0];
        for (int v : prev) ans = Math.min(ans, v);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(minFallingPathSum(new int[][]{{2,1,3},{6,5,4},{7,8,9}}));
        System.out.println(minFallingPathSum(new int[][]{{-19,57},{-40,-5}}));
    }
}
