/**
 * Problem: Find all unique quadruplets summing to target
 * Difficulty: Medium
 * Pattern: Sorting + Two Pointers
 * Approach: Four loops with Set as brute, triple loop + HashSet as better, two fixed indices + two pointers as optimal.
 * TC: O(N^4) brute, O(N^3) better/optimal
 * SC: O(N) better, O(1) extra optimal (excluding output)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class FourSum {

    // Brute: check all quadruplets and store sorted copies in a Set
    static List<List<Integer>> fourSumBrute(int[] arr, int target) {
        if (arr == null || arr.length < 4) {
            return new ArrayList<>();
        }
        Set<List<Integer>> set = new HashSet<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    for (int l = k + 1; l < n; l++) {
                        long sum = (long) arr[i] + arr[j] + arr[k] + arr[l];
                        if (sum == target) {
                            List<Integer> q = Arrays.asList(arr[i], arr[j], arr[k], arr[l]);
                            Collections.sort(q);
                            set.add(q);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }

    // Better: fix i, j and use HashSet to match the remaining two values
    static List<List<Integer>> fourSumBetter(int[] arr, int target) {
        if (arr == null || arr.length < 4) {
            return new ArrayList<>();
        }
        Set<List<Integer>> set = new HashSet<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                Set<Long> seen = new HashSet<>();
                for (int k = j + 1; k < n; k++) {
                    long fourth = (long) target - arr[i] - arr[j] - arr[k];
                    if (seen.contains(fourth)) {
                        List<Integer> q = Arrays.asList(arr[i], arr[j], arr[k], (int) fourth);
                        Collections.sort(q);
                        set.add(q);
                    }
                    seen.add((long) arr[k]);
                }
            }
        }
        return new ArrayList<>(set);
    }
}
