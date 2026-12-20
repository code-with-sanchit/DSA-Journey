/**
 * Problem: Search target in a fully sorted M x N matrix (each row starts greater than previous row ends)
 * Difficulty: Medium
 * Pattern: Binary Search on Flattened Matrix
 * Approach: Full matrix scan as brute, binary search inside matching row as better, virtual 1D binary search as optimal.
 * TC: O(M * N) brute, O(M + log N) better, O(log(M * N)) optimal
 * SC: O(1)
 */

class SearchIn2DMatrixI {

    // Brute: scan every cell
    static boolean searchBrute(int[][] mat, int target) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return false;
        for (int[] row : mat) {
            for (int val : row) {
                if (val == target) return true;
            }
        }
        return false;
    }

    // Better: find candidate row then binary search that row
    static boolean searchBetter(int[][] mat, int target) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return false;
        int cols = mat[0].length;
        for (int[] row : mat) {
            if (target >= row[0] && target <= row[cols - 1]) {
                int l = 0, r = cols - 1;
                while (l <= r) {
                    int m = l + (r - l) / 2;
                    if (row[m] == target) return true;
                    if (row[m] < target) l = m + 1;
                    else r = m - 1;
                }
                return false;
            }
        }
        return false;
    }
}
