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
}
