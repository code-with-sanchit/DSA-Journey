/**
 * Problem: Rearrange an array into the next lexicographically greater permutation in place
 * Difficulty: Medium
 * Pattern: In-Place Array Manipulation
 * Approach: Find the rightmost dip index, swap with the next larger element to its right, then reverse the suffix.
 *           Only one optimal in-place algorithm exists for general sizes without generating all N! permutations.
 * TC: O(N)
 * SC: O(1)
 */

import java.util.Arrays;

class NextPermutation {

    // Optimal: find break point, swap next greater, reverse suffix
    static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            l++;
            r--;
        }
    }

    static void nextPermutation(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        int dip = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) {
                dip = i;
                break;
            }
        }
        if (dip == -1) {
            reverse(arr, 0, n - 1);
            return;
        }
        for (int i = n - 1; i > dip; i--) {
            if (arr[i] > arr[dip]) {
                int t = arr[i];
                arr[i] = arr[dip];
                arr[dip] = t;
                break;
            }
        }
        reverse(arr, dip + 1, n - 1);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        nextPermutation(a);
        System.out.println(Arrays.toString(a));

        int[] b = {3, 2, 1};
        nextPermutation(b);
        System.out.println(Arrays.toString(b));

        int[] c = {2, 1, 5, 4, 3, 0, 0};
        nextPermutation(c);
        System.out.println(Arrays.toString(c));
    }
}
