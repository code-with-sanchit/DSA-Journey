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
}
