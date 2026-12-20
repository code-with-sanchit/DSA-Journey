/**
 * Problem: Find the intersection (with duplicates matched one-to-one) of two sorted arrays
 * Difficulty: Easy
 * Pattern: Two Pointers
 * Approach: Nested scan with visited array as brute, HashMap counts as better, or two pointers as optimal.
 * TC: O(N * M) brute, O(N + M) better/optimal
 * SC: O(M) brute/better, O(1) extra optimal
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class IntersectionOfTwoSortedArrays {

    // Brute: match each element in a with an unused element in b
    static List<Integer> intersectionBrute(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        if (a == null || b == null) {
            return res;
        }
        boolean[] used = new boolean[b.length];
        for (int num : a) {
            for (int j = 0; j < b.length; j++) {
                if (b[j] == num && !used[j]) {
                    res.add(num);
                    used[j] = true;
                    break;
                }
                if (b[j] > num) {
                    break;
                }
            }
        }
        return res;
    }

    // Better: frequency map on second array
    static List<Integer> intersectionBetter(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        if (a == null || b == null) {
            return res;
        }
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : b) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (int num : a) {
            int cnt = freq.getOrDefault(num, 0);
            if (cnt > 0) {
                res.add(num);
                freq.put(num, cnt - 1);
            }
        }
        return res;
    }

    // Optimal: two pointers advance together on sorted arrays
    static List<Integer> intersectionOptimal(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        if (a == null || b == null) {
            return res;
        }
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } else if (a[i] > b[j]) {
                j++;
            } else {
                res.add(a[i]);
                i++;
                j++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 3, 4, 5, 6};
        int[] b = {2, 2, 3, 5};
        System.out.println("brute: " + intersectionBrute(a, b));
        System.out.println("better: " + intersectionBetter(a, b));
        System.out.println("optimal: " + intersectionOptimal(a, b));
    }
}
