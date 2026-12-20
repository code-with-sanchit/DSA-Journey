/**
 * Problem: Find all unique triplets in an array that sum to zero
 * Difficulty: Medium
 * Pattern: Sorting + Two Pointers
 * Approach: Triple loop with Set as brute, HashSet lookup inside double loop as better, sort + two pointers as optimal.
 * TC: O(N^3) brute, O(N^2) better/optimal
 * SC: O(N) better, O(1) extra optimal (excluding output)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class ThreeSum {

    // Brute: check every triplet and deduplicate using a Set
    static List<List<Integer>> threeSumBrute(int[] arr) {
        if (arr == null || arr.length < 3) {
            return new ArrayList<>();
        }
        Set<List<Integer>> set = new HashSet<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (arr[i] + arr[j] + arr[k] == 0) {
                        List<Integer> t = Arrays.asList(arr[i], arr[j], arr[k]);
                        Collections.sort(t);
                        set.add(t);
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }

    // Better: fix i and find pairs with HashSet
    static List<List<Integer>> threeSumBetter(int[] arr) {
        if (arr == null || arr.length < 3) {
            return new ArrayList<>();
        }
        Set<List<Integer>> res = new HashSet<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int third = -(arr[i] + arr[j]);
                if (seen.contains(third)) {
                    List<Integer> t = Arrays.asList(arr[i], arr[j], third);
                    Collections.sort(t);
                    res.add(t);
                }
                seen.add(arr[j]);
            }
        }
        return new ArrayList<>(res);
    }
}
