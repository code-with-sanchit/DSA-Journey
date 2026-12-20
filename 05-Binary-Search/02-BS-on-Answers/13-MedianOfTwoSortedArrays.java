/**
 * Problem: Find the median of two sorted arrays
 * Difficulty: Hard
 * Pattern: Binary Search Partition
 * Approach: Merge arrays as brute, two-pointer counter without storing as better, partition binary search as optimal.
 * TC: O(M + N) brute/better, O(log min(M, N)) optimal
 * SC: O(M + N) brute, O(1) better/optimal
 */

class MedianOfTwoSortedArrays {

    // Brute: merge both arrays and pick middle element(s)
    static double medianBrute(int[] a, int[] b) {
        if (a == null) a = new int[0];
        if (b == null) b = new int[0];
        int m = a.length, n = b.length;
        if (m + n == 0) return -1;
        int[] merged = new int[m + n];
        int i = 0, j = 0, k = 0;
        while (i < m && j < n) {
            merged[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
        }
        while (i < m) merged[k++] = a[i++];
        while (j < n) merged[k++] = b[j++];
        int total = m + n;
        if (total % 2 == 1) return merged[total / 2];
        return (merged[total / 2 - 1] + merged[total / 2]) / 2.0;
    }
}
