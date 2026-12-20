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

    // Optimal: reuse first row and first column as markers plus one col0 flag
    static void setZeroesOptimal(int[][] mat) {
        if (mat == null || mat.length == 0) {
            return;
        }
        int m = mat.length, n = mat[0].length;
        boolean col0Zero = false;
        for (int i = 0; i < m; i++) {
            if (mat[i][0] == 0) {
                col0Zero = true;
            }
            for (int j = 1; j < n; j++) {
                if (mat[i][j] == 0) {
                    mat[i][0] = 0;
                    mat[0][j] = 0;
                }
            }
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][0] == 0 || mat[0][j] == 0) {
                    mat[i][j] = 0;
                }
            }
        }
        if (mat[0][0] == 0) {
            Arrays.fill(mat[0], 0);
        }
        if (col0Zero) {
            for (int i = 0; i < m; i++) {
                mat[i][0] = 0;
            }
        }
    }

    public static void main(String[] args) {
        int[][] m1 = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        setZeroesBrute(m1);
        System.out.println(Arrays.deepToString(m1));

        int[][] m2 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        setZeroesBetter(m2);
        System.out.println(Arrays.deepToString(m2));

        int[][] m3 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        setZeroesOptimal(m3);
        System.out.println(Arrays.deepToString(m3));
    }
}
