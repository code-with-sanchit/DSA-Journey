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
}
