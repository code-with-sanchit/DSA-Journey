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

    // Optimal: Dutch National Flag partitions 0s, 1s, 2s in a single pass
    static void sortOptimal(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int low = 0, mid = 0, high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                int t = arr[low];
                arr[low] = arr[mid];
                arr[mid] = t;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int t = arr[mid];
                arr[mid] = arr[high];
                arr[high] = t;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {2, 0, 2, 1, 1, 0};
        sortBrute(a);
        System.out.println(Arrays.toString(a));

        int[] b = {2, 0, 1};
        sortBetter(b);
        System.out.println(Arrays.toString(b));

        int[] c = {1, 2, 0, 2, 1, 0, 1, 0};
        sortOptimal(c);
        System.out.println(Arrays.toString(c));
    }
}
