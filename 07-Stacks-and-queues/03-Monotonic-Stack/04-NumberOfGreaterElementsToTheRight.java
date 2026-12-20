/**
 * Problem: For each queried index, count how many elements strictly greater lie to its right
 * Difficulty: Medium
 * Pattern: Query Scan / Merge Sort Counting
 * Approach: Scan rightward for each query as brute, or precompute counts for all indices via merge sort as optimal.
 * TC: O(Q * N) brute, O(N log N + Q) optimal
 * SC: O(Q) brute, O(N + Q) optimal
 */

import java.util.Arrays;

class NumberOfGreaterElementsToTheRight {

    // Brute: scan right for each query index
    static int[] countBrute(int[] arr, int[] queries) {
        if (arr == null || queries == null) return new int[0];
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i];
            if (idx < 0 || idx >= arr.length) continue;
            int cnt = 0;
            for (int j = idx + 1; j < arr.length; j++) {
                if (arr[j] > arr[idx]) cnt++;
            }
            res[i] = cnt;
        }
        return res;
    }

    // Optimal: merge sort on (value, originalIndex) counts greater elements on right
    static void mergeCount(int[] arr, int[] idx, int[] tmp, int[] greater, int l, int m, int r) {
        int i = l, j = m + 1, k = l;
        while (i <= m && j <= r) {
            if (arr[idx[i]] < arr[idx[j]]) {
                greater[idx[i]] += (r - j + 1);
                tmp[k++] = idx[i++];
            } else {
                tmp[k++] = idx[j++];
            }
        }
        while (i <= m) tmp[k++] = idx[i++];
        while (j <= r) tmp[k++] = idx[j++];
        System.arraycopy(tmp, l, idx, l, r - l + 1);
    }

    static void mergeSort(int[] arr, int[] idx, int[] tmp, int[] greater, int l, int r) {
        if (l >= r) return;
        int m = l + (r - l) / 2;
        mergeSort(arr, idx, tmp, greater, l, m);
        mergeSort(arr, idx, tmp, greater, m + 1, r);
        mergeCount(arr, idx, tmp, greater, l, m, r);
    }

    static int[] countOptimal(int[] arr, int[] queries) {
        if (arr == null || queries == null) return new int[0];
        int n = arr.length;
        int[] idx = new int[n], tmp = new int[n], greater = new int[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        if (n > 1) mergeSort(arr, idx, tmp, greater, 0, n - 1);
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int q = queries[i];
            res[i] = (q >= 0 && q < n) ? greater[q] : 0;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, 2, 7, 5, 8, 10, 6};
        int[] q = {0, 5};
        System.out.println(Arrays.toString(countBrute(arr, q)));
        System.out.println(Arrays.toString(countOptimal(arr, q)));
        System.out.println(Arrays.toString(countOptimal(new int[]{10, 9, 8}, new int[]{0, 1, 2})));
    }
}
