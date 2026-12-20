/**
 * Problem: Find the median of an odd-sized row-wise sorted matrix
 * Difficulty: Hard
 * Pattern: Binary Search on Value Space
 * Approach: Flatten and sort as brute, or binary search value range counting elements <= mid using row upperBound.
 * TC: O(M*N log(M*N)) brute, O(log(max-min) * M log N) optimal
 * SC: O(M * N) brute, O(1) optimal
 */

import java.util.Arrays;

class MedianInRowWiseSortedMatrix {

    // Brute: flatten matrix, sort, and return middle element
    static int medianBrute(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return -1;
        int m = mat.length, n = mat[0].length;
        int[] flat = new int[m * n];
        int k = 0;
        for (int[] row : mat) {
            for (int val : row) flat[k++] = val;
        }
        Arrays.sort(flat);
        return flat[flat.length / 2];
    }

    // Optimal: binary search value space counting elements <= mid
    static int countLessEqual(int[] row, int x) {
        int low = 0, high = row.length - 1, ans = row.length;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (row[mid] > x) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static int medianOptimal(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) return -1;
        int m = mat.length, n = mat[0].length;
        int low = mat[0][0], high = mat[0][n - 1];
        for (int r = 1; r < m; r++) {
            low = Math.min(low, mat[r][0]);
            high = Math.max(high, mat[r][n - 1]);
        }
        int need = (m * n) / 2;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int count = 0;
            for (int[] row : mat) {
                count += countLessEqual(row, mid);
            }
            if (count <= need) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        int[][] m1 = {{1, 3, 5}, {2, 6, 9}, {3, 6, 9}};
        System.out.println(medianBrute(m1));
        System.out.println(medianOptimal(m1));
        System.out.println(medianOptimal(new int[][]{{1, 2, 3}}));
    }
}
