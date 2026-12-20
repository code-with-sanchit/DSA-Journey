/**
 * Problem: Find index of the row with the maximum number of 1s in a row-wise sorted binary matrix
 * Difficulty: Easy
 * Pattern: Binary Search on Each Row
 * Approach: Count 1s in every row linearly as brute, or find first 1 via binary search per row as optimal.
 * TC: O(M * N) brute, O(M log N) optimal
 * SC: O(1)
 */

class RowWithMaximumOnes {

    // Brute: count ones in every row
    static int rowMaxOnesBrute(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return -1;
        int maxCnt = 0, bestRow = -1;
        for (int r = 0; r < mat.length; r++) {
            int cnt = 0;
            for (int val : mat[r]) cnt += val;
            if (cnt > maxCnt) {
                maxCnt = cnt;
                bestRow = r;
            }
        }
        return bestRow;
    }
}
