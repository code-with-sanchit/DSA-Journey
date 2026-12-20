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

    // Optimal: two pointers merge while checking last added value for duplicates
    static void addUnique(List<Integer> list, int val) {
        if (list.isEmpty() || list.get(list.size() - 1) != val) {
            list.add(val);
        }
    }

    static List<Integer> unionOptimal(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        if (a == null) a = new int[0];
        if (b == null) b = new int[0];
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                addUnique(res, a[i++]);
            } else {
                addUnique(res, b[j++]);
            }
        }
        while (i < a.length) addUnique(res, a[i++]);
        while (j < b.length) addUnique(res, b[j++]);
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {2, 3, 4, 4, 5, 6};
        System.out.println("brute: " + unionBrute(a, b));
        System.out.println("optimal: " + unionOptimal(a, b));
        System.out.println("empty: " + unionOptimal(new int[0], new int[]{1, 1, 2}));
    }
}
