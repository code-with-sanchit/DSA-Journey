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

    // Better: track only the two middle elements during merge scan
    static double medianBetter(int[] a, int[] b) {
        if (a == null) a = new int[0];
        if (b == null) b = new int[0];
        int m = a.length, n = b.length;
        int total = m + n;
        if (total == 0) return -1;
        int idx2 = total / 2, idx1 = idx2 - 1;
        int v1 = 0, v2 = 0, cnt = 0, i = 0, j = 0;
        while (i < m && j < n) {
            int val = (a[i] <= b[j]) ? a[i++] : b[j++];
            if (cnt == idx1) v1 = val;
            if (cnt == idx2) v2 = val;
            cnt++;
        }
        while (i < m) {
            int val = a[i++];
            if (cnt == idx1) v1 = val;
            if (cnt == idx2) v2 = val;
            cnt++;
        }
        while (j < n) {
            int val = b[j++];
            if (cnt == idx1) v1 = val;
            if (cnt == idx2) v2 = val;
            cnt++;
        }
        return (total % 2 == 1) ? v2 : (v1 + v2) / 2.0;
    }
}
