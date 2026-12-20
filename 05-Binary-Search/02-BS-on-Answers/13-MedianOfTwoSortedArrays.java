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

    // Optimal: binary search partition cut on the smaller array
    static double medianOptimal(int[] a, int[] b) {
        if (a == null) a = new int[0];
        if (b == null) b = new int[0];
        if (a.length > b.length) return medianOptimal(b, a);
        int m = a.length, n = b.length;
        if (m + n == 0) return -1;
        int leftHalf = (m + n + 1) / 2;
        int low = 0, high = m;
        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = leftHalf - cut1;
            int l1 = (cut1 > 0) ? a[cut1 - 1] : Integer.MIN_VALUE;
            int l2 = (cut2 > 0) ? b[cut2 - 1] : Integer.MIN_VALUE;
            int r1 = (cut1 < m) ? a[cut1] : Integer.MAX_VALUE;
            int r2 = (cut2 < n) ? b[cut2] : Integer.MAX_VALUE;
            if (l1 <= r2 && l2 <= r1) {
                if ((m + n) % 2 == 1) return Math.max(l1, l2);
                return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
            } else if (l1 > r2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(medianBrute(new int[]{1, 3}, new int[]{2}));
        System.out.println(medianBetter(new int[]{1, 2}, new int[]{3, 4}));
        System.out.println(medianOptimal(new int[]{1, 3, 4, 7, 10, 12}, new int[]{2, 3, 6, 15}));
    }
}
