/**
 * Problem: Sort an array containing only 0s, 1s, and 2s in place
 * Difficulty: Medium
 * Pattern: Dutch National Flag (Three Pointers)
 * Approach: Library sort as brute, count 0/1/2 frequencies as better, three-way partition in one pass as optimal.
 * TC: O(N log N) brute, O(N) better/optimal
 * SC: O(1)
 */

import java.util.Arrays;

class SortZerosOnesTwos {

    // Brute: built-in sort
    static void sortBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        Arrays.sort(arr);
    }

    // Better: count occurrences in pass 1, overwrite in pass 2
    static void sortBetter(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int c0 = 0, c1 = 0, c2 = 0;
        for (int num : arr) {
            if (num == 0) c0++;
            else if (num == 1) c1++;
            else c2++;
        }
        int idx = 0;
        while (c0-- > 0) arr[idx++] = 0;
        while (c1-- > 0) arr[idx++] = 1;
        while (c2-- > 0) arr[idx++] = 2;
    }
}
