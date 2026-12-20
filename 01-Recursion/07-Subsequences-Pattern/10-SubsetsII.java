/**
 * Problem: Generate all unique subsets of an array that may contain duplicates
 * Difficulty: Medium
 * Pattern: Backtracking with Duplicate Skipping
 * Approach: Collect subsets into a Set for brute, or sort and skip duplicate values at the same recursion depth.
 * TC: O(n * 2^n)
 * SC: O(n) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class SubsetsII {

    // Brute: use a Set to deduplicate all generated subsets
    static void helperSet(int[] arr, int idx, List<Integer> cur, Set<List<Integer>> set) {
        if (idx == arr.length) {
            set.add(new ArrayList<>(cur));
            return;
        }
        cur.add(arr[idx]);
        helperSet(arr, idx + 1, cur, set);
        cur.remove(cur.size() - 1);
        helperSet(arr, idx + 1, cur, set);
    }

    static List<List<Integer>> subsetsWithDupBrute(int[] nums) {
        if (nums == null) {
            return new ArrayList<>();
        }
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        Set<List<Integer>> set = new HashSet<>();
        helperSet(sorted, 0, new ArrayList<>(), set);
        return new ArrayList<>(set);
    }

    // Optimal: skip equal elements at the same recursion level
    static void helperOpt(int[] arr, int start, List<Integer> cur, List<List<Integer>> res) {
        res.add(new ArrayList<>(cur));
        for (int i = start; i < arr.length; i++) {
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }
            cur.add(arr[i]);
            helperOpt(arr, i + 1, cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> subsetsWithDupOptimal(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null) {
            return res;
        }
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        helperOpt(sorted, 0, new ArrayList<>(), res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("brute: " + subsetsWithDupBrute(new int[]{1, 2, 2}));
        System.out.println("optimal: " + subsetsWithDupOptimal(new int[]{1, 2, 2}));
        System.out.println("single: " + subsetsWithDupOptimal(new int[]{0}));
    }
}
