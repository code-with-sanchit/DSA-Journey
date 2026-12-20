/**
 * Problem: Find coordinates [row, col] of any peak element in a 2D grid (strictly greater than 4 neighbors)
 * Difficulty: Medium
 * Pattern: Binary Search on Columns
 * Approach: Check every cell against its 4 neighbors as brute, or binary search middle column max as optimal.
 * TC: O(M * N) brute, O(M log N) optimal
 * SC: O(1)
 */

import java.util.Arrays;

class FindPeakElementII {

    // Brute: check all cells against their 4 adjacent neighbors
    static int[] findPeakBrute(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return new int[]{-1, -1};
        int m = mat.length, n = mat[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int v = mat[r][c];
                boolean up = (r == 0) || v > mat[r - 1][c];
                boolean down = (r == m - 1) || v > mat[r + 1][c];
                boolean left = (c == 0) || v > mat[r][c - 1];
                boolean right = (c == n - 1) || v > mat[r][c + 1];
                if (up && down && left && right) return new int[]{r, c};
            }
        }
        return new int[]{-1, -1};
    }

    // Optimal: binary search columns, picking row maximum inside mid column
    static int[] findPeakOptimal(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return new int[]{-1, -1};
        int m = mat.length, n = mat[0].length;
        int low = 0, high = n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int maxRow = 0;
            for (int r = 1; r < m; r++) {
                if (mat[r][mid] > mat[maxRow][mid]) {
                    maxRow = r;
                }
            }
            int left = (mid > 0) ? mat[maxRow][mid - 1] : -1;
            int right = (mid < n - 1) ? mat[maxRow][mid + 1] : -1;
            if (mat[maxRow][mid] > left && mat[maxRow][mid] > right) {
                return new int[]{maxRow, mid};
            } else if (left > mat[maxRow][mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(findPeakBrute(new int[][]{{1, 4}, {3, 2}})));
        System.out.println(Arrays.toString(findPeakOptimal(new int[][]{{10, 20, 15}, {21, 30, 14}, {7, 16, 32}})));
        System.out.println(Arrays.toString(findPeakOptimal(new int[][]{{42}})));
    }
}
