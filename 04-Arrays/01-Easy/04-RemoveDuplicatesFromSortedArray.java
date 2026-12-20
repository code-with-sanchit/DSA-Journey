/**
 * Problem: Remove duplicates in place from a sorted array and return count of unique elements
 * Difficulty: Easy
 * Pattern: Two Pointers
 * Approach: Deduplicate with a LinkedHashSet as brute, or overwrite duplicates using slow/fast pointers.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

class RemoveDuplicatesFromSortedArray {

    // Brute: insert into LinkedHashSet to preserve sorted order, then copy back
    static int removeBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        int idx = 0;
        for (int val : set) {
            arr[idx++] = val;
        }
        return idx;
    }

    // Optimal: slow pointer marks last unique slot while fast pointer scans
    static int removeOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 4, 4};
        int k1 = removeBrute(a);
        System.out.println(k1 + " -> " + Arrays.toString(Arrays.copyOf(a, k1)));

        int[] b = {0, 0, 1, 1, 1, 2, 2, 3};
        int k2 = removeOptimal(b);
        System.out.println(k2 + " -> " + Arrays.toString(Arrays.copyOf(b, k2)));

        System.out.println(removeOptimal(new int[0]));
    }
}
