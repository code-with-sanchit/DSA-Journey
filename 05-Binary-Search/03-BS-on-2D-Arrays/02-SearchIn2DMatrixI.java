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

    // Optimal: treat matrix as sorted 1D array of length m * n
    static boolean searchOptimal(int[][] mat, int target) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return false;
        int m = mat.length, n = mat[0].length;
        int low = 0, high = m * n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int val = mat[mid / n][mid % n];
            if (val == target) return true;
            if (val < target) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        System.out.println(searchBrute(m, 3));
        System.out.println(searchBetter(m, 13));
        System.out.println(searchOptimal(m, 34));
    }
}
