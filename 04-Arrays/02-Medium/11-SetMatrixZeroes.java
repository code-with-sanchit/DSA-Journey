/**
 * Problem: If any cell in an M x N matrix is 0, set its entire row and column to 0 in place
 * Difficulty: Medium
 * Pattern: In-Place Matrix Marking
 * Approach: Clone matrix as brute, track row/col boolean markers as better, or reuse row 0 and col 0 as markers.
 * TC: O(M * N) better/optimal
 * SC: O(M * N) brute, O(M + N) better, O(1) optimal
 */

import java.util.Arrays;

class SetMatrixZeroes {

    // Brute: copy original matrix so newly written zeros do not trigger extra clears
    static void setZeroesBrute(int[][] mat) {
        if (mat == null || mat.length == 0) {
            return;
        }
        int m = mat.length, n = mat[0].length;
        int[][] copy = new int[m][n];
        for (int i = 0; i < m; i++) {
            copy[i] = Arrays.copyOf(mat[i], n);
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (copy[i][j] == 0) {
                    Arrays.fill(mat[i], 0);
                    for (int r = 0; r < m; r++) {
                        mat[r][j] = 0;
                    }
                }
            }
        }
    }

    // Better: separate row and column boolean arrays
    static void setZeroesBetter(int[][] mat) {
        if (mat == null || mat.length == 0) {
            return;
        }
        int m = mat.length, n = mat[0].length;
        boolean[] rowZero = new boolean[m];
        boolean[] colZero = new boolean[n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    rowZero[i] = true;
                    colZero[j] = true;
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rowZero[i] || colZero[j]) {
                    mat[i][j] = 0;
                }
            }
        }
    }
}
