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

    // Optimal: sort then use two pointers skipping duplicates
    static List<List<Integer>> threeSumOptimal(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        if (arr == null || arr.length < 3) {
            return res;
        }
        int[] a = Arrays.copyOf(arr, arr.length);
        Arrays.sort(a);
        int n = a.length;
        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }
            int l = i + 1, r = n - 1;
            while (l < r) {
                long sum = (long) a[i] + a[l] + a[r];
                if (sum == 0) {
                    res.add(Arrays.asList(a[i], a[l], a[r]));
                    l++;
                    r--;
                    while (l < r && a[l] == a[l - 1]) l++;
                    while (l < r && a[r] == a[r + 1]) r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {-1, 0, 1, 2, -1, -4};
        System.out.println("brute: " + threeSumBrute(a));
        System.out.println("better: " + threeSumBetter(a));
        System.out.println("optimal: " + threeSumOptimal(a));
    }
}
