/**
 * Problem: Find the sorted union (distinct elements) of two sorted arrays
 * Difficulty: Easy
 * Pattern: Two Pointers
 * Approach: Insert both arrays into a TreeSet as brute, or merge with two pointers skipping duplicates.
 * TC: O((N + M) log(N + M)) brute, O(N + M) optimal
 * SC: O(N + M)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

class UnionOfTwoSortedArrays {

    // Brute: insert every value into a TreeSet
    static List<Integer> unionBrute(int[] a, int[] b) {
        TreeSet<Integer> set = new TreeSet<>();
        if (a != null) {
            for (int num : a) set.add(num);
        }
        if (b != null) {
            for (int num : b) set.add(num);
        }
        return new ArrayList<>(set);
    }
}
