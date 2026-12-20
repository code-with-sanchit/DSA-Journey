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

    // Optimal: binary search how many elements to take from smaller array
    static int kthOptimal(int[] a, int[] b, int k) {
        if (a == null) a = new int[0];
        if (b == null) b = new int[0];
        if (a.length > b.length) return kthOptimal(b, a, k);
        int m = a.length, n = b.length;
        if (k <= 0 || k > m + n) return -1;
        int low = Math.max(0, k - n);
        int high = Math.min(k, m);
        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = k - cut1;
            int l1 = (cut1 > 0) ? a[cut1 - 1] : Integer.MIN_VALUE;
            int l2 = (cut2 > 0) ? b[cut2 - 1] : Integer.MIN_VALUE;
            int r1 = (cut1 < m) ? a[cut1] : Integer.MAX_VALUE;
            int r2 = (cut2 < n) ? b[cut2] : Integer.MAX_VALUE;
            if (l1 <= r2 && l2 <= r1) {
                return Math.max(l1, l2);
            } else if (l1 > r2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(kthBrute(new int[]{2, 3, 6, 7, 9}, new int[]{1, 4, 8, 10}, 5));
        System.out.println(kthOptimal(new int[]{100, 112, 256, 349, 770}, new int[]{72, 86, 113, 119, 265, 445, 892}, 7));
        System.out.println(kthOptimal(new int[]{1, 2}, new int[]{3, 4}, 5));
    }
}
