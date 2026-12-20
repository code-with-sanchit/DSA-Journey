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
}
