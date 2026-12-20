/**
 * Problem: Rotate an N x N matrix 90 degrees clockwise in place
 * Difficulty: Medium
 * Pattern: Transpose + Reverse Rows
 * Approach: Write into a new matrix at [j][n-1-i] as brute, or transpose then reverse each row in place.
 * TC: O(N^2)
 * SC: O(N^2) brute, O(1) optimal
 */

import java.util.Arrays;

class RotateMatrixBy90Degrees {

    // Brute: map each cell into a new rotated matrix
    static int[][] rotateBrute(int[][] mat) {
        if (mat == null || mat.length == 0) {
            return new int[0][0];
        }
        int n = mat.length;
        int[][] res = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[j][n - 1 - i] = mat[i][j];
            }
        }
        return res;
    }
}
