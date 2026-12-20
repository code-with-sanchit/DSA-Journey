/**
 * Problem: Return all elements of a matrix in spiral order
 * Difficulty: Medium
 * Pattern: Layer Boundaries Simulation
 * Approach: Maintain top, bottom, left, and right boundaries and shrink inward after each edge pass.
 *           Only one optimal traversal exists for spiral order.
 * TC: O(M * N)
 * SC: O(1) extra (excluding output list)
 */

import java.util.ArrayList;
import java.util.List;

class SpiralMatrix {

    // Optimal: peel outer boundary layer by layer
    static List<Integer> spiralOrder(int[][] mat) {
        List<Integer> res = new ArrayList<>();
        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return res;
        }
        int top = 0, bottom = mat.length - 1;
        int left = 0, right = mat[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                res.add(mat[top][c]);
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                res.add(mat[r][right]);
            }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    res.add(mat[bottom][c]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    res.add(mat[r][left]);
                }
                left++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
        System.out.println(spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}));
        System.out.println(spiralOrder(new int[][]{{7}}));
    }
}
