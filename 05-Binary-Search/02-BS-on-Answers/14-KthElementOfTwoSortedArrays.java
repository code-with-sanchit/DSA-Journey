/**
 * Problem: Find the Kth smallest element (1-indexed) in the combined sorted order of two sorted arrays
 * Difficulty: Hard
 * Pattern: Binary Search Partition
 * Approach: Two-pointer merge walk as brute, or binary search partition cut of size K as optimal.
 * TC: O(K) brute, O(log min(M, N)) optimal
 * SC: O(1)
 */

class KthElementOfTwoSortedArrays {

    // Brute: advance two pointers until k elements have been seen
    static int kthBrute(int[] a, int[] b, int k) {
        if (a == null) a = new int[0];
        if (b == null) b = new int[0];
        if (k <= 0 || k > a.length + b.length) return -1;
        int i = 0, j = 0, cnt = 0;
        while (i < a.length && j < b.length) {
            int val = (a[i] <= b[j]) ? a[i++] : b[j++];
            if (++cnt == k) return val;
        }
        while (i < a.length) {
            int val = a[i++];
            if (++cnt == k) return val;
        }
        while (j < b.length) {
            int val = b[j++];
            if (++cnt == k) return val;
        }
        return -1;
    }
}
