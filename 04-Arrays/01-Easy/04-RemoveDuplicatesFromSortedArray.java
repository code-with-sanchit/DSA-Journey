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
}
