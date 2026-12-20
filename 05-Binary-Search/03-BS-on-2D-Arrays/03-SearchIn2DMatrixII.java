/**
 * Problem: Search target in a matrix sorted ascending left-to-right and top-to-bottom
 * Difficulty: Medium
 * Pattern: Staircase Search
 * Approach: Full scan as brute, binary search every row as better, start at top-right corner as optimal.
 * TC: O(M * N) brute, O(M log N) better, O(M + N) optimal
 * SC: O(1)
 */

class SearchIn2DMatrixII {

    // Brute: scan all cells
    static boolean searchBrute(int[][] mat, int target) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return false;
        for (int[] row : mat) {
            for (int val : row) {
                if (val == target) return true;
            }
        }
        return false;
    }

    // Better: binary search each row
    static boolean searchBetter(int[][] mat, int target) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return false;
        int n = mat[0].length;
        for (int[] row : mat) {
            if (target < row[0] || target > row[n - 1]) continue;
            int l = 0, r = n - 1;
            while (l <= r) {
                int m = l + (r - l) / 2;
                if (row[m] == target) return true;
                if (row[m] < target) l = m + 1;
                else r = m - 1;
            }
        }
        return false;
    }
}
