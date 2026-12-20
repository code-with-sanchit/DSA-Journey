/**
 * Problem: Find the largest rectangle containing only '1's in a binary matrix
 * Difficulty: Hard
 * Pattern: Row Height DP + Monotonic Stack
 * Approach: Update column heights row-by-row as DP state and compute Largest Rectangle in Histogram per row.
 * TC: O(M * N)
 * SC: O(N)
 */

import java.util.Stack;

class MaximalRectangle {

    static int maxHist(int[] h) {
        int n = h.length, best = 0;
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : h[i];
            while (!st.isEmpty() && h[st.peek()] >= cur) {
                int height = h[st.pop()];
                int width = st.isEmpty() ? i : (i - st.peek() - 1);
                best = Math.max(best, height * width);
            }
            st.push(i);
        }
        return best;
    }

    static int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int cols = matrix[0].length, best = 0;
        int[] heights = new int[cols];
        for (char[] row : matrix) {
            for (int c = 0; c < cols; c++) {
                heights[c] = (row[c] == '1') ? heights[c] + 1 : 0;
            }
            best = Math.max(best, maxHist(heights));
        }
        return best;
    }

    public static void main(String[] args) {
        char[][] mat = {
            {'1','0','1','0','0'},
            {'1','0','1','1','1'},
            {'1','1','1','1','1'},
            {'1','0','0','1','0'}
        };
        System.out.println(maximalRectangle(mat));
        System.out.println(maximalRectangle(new char[][]{{'0'}}));
    }
}
