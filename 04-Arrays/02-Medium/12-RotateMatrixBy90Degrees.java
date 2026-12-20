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

    // Optimal: transpose across main diagonal, then reverse every row
    static void rotateOptimal(int[][] mat) {
        if (mat == null || mat.length == 0) {
            return;
        }
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int t = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = t;
            }
        }
        for (int i = 0; i < n; i++) {
            int l = 0, r = n - 1;
            while (l < r) {
                int t = mat[i][l];
                mat[i][l] = mat[i][r];
                mat[i][r] = t;
                l++;
                r--;
            }
        }
    }

    public static void main(String[] args) {
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println(Arrays.deepToString(rotateBrute(m1)));

        rotateOptimal(m1);
        System.out.println(Arrays.deepToString(m1));

        int[][] m2 = {{5, 1}, {2, 4}};
        rotateOptimal(m2);
        System.out.println(Arrays.deepToString(m2));
    }
}
