/**
 * Problem: Merge two sorted arrays so first holds smallest M values and second holds largest N values without extra space
 * Difficulty: Hard
 * Pattern: Two Pointers / Gap Method (Shell Sort Idea)
 * Approach: Merge into extra array as brute, swap boundary ends + sort as better, or gap method as optimal.
 * TC: O(M + N) brute with space, O((M+N) log(M+N)) optimal without extra space
 * SC: O(M + N) brute, O(1) better/optimal
 */

import java.util.Arrays;

class MergeSortedArrayWithoutExtraSpace {

    // Brute: merge into temporary array then copy back
    static void mergeBrute(int[] a, int[] b) {
        if (a == null || b == null) {
            return;
        }
        int m = a.length, n = b.length;
        int[] temp = new int[m + n];
        int i = 0, j = 0, k = 0;
        while (i < m && j < n) {
            temp[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
        }
        while (i < m) temp[k++] = a[i++];
        while (j < n) temp[k++] = b[j++];
        System.arraycopy(temp, 0, a, 0, m);
        System.arraycopy(temp, m, b, 0, n);
    }

    // Better: swap largest of a with smallest of b while out of order, then sort both
    static void mergeBetter(int[] a, int[] b) {
        if (a == null || b == null) {
            return;
        }
        int i = a.length - 1;
        int j = 0;
        while (i >= 0 && j < b.length && a[i] > b[j]) {
            int t = a[i];
            a[i] = b[j];
            b[j] = t;
            i--;
            j++;
        }
        Arrays.sort(a);
        Arrays.sort(b);
    }

    // Optimal: Gap method compares elements gap apart across virtual combined array
    static void swapIfGreater(int[] a, int[] b, int idx1, int idx2) {
        int m = a.length;
        int v1 = (idx1 < m) ? a[idx1] : b[idx1 - m];
        int v2 = (idx2 < m) ? a[idx2] : b[idx2 - m];
        if (v1 > v2) {
            if (idx1 < m) a[idx1] = v2;
            else b[idx1 - m] = v2;
            if (idx2 < m) a[idx2] = v1;
            else b[idx2 - m] = v1;
        }
    }

    static void mergeOptimal(int[] a, int[] b) {
        if (a == null || b == null) {
            return;
        }
        int total = a.length + b.length;
        int gap = (total + 1) / 2;
        while (gap > 0) {
            int left = 0;
            int right = gap;
            while (right < total) {
                swapIfGreater(a, b, left, right);
                left++;
                right++;
            }
            if (gap == 1) {
                break;
            }
            gap = (gap + 1) / 2;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {1, 4, 8, 10}, b1 = {2, 3, 9};
        mergeBrute(a1, b1);
        System.out.println(Arrays.toString(a1) + " | " + Arrays.toString(b1));

        int[] a2 = {1, 4, 8, 10}, b2 = {2, 3, 9};
        mergeBetter(a2, b2);
        System.out.println(Arrays.toString(a2) + " | " + Arrays.toString(b2));

        int[] a3 = {1, 3, 5, 7}, b3 = {0, 2, 6, 8, 9};
        mergeOptimal(a3, b3);
        System.out.println(Arrays.toString(a3) + " | " + Arrays.toString(b3));
    }
}
