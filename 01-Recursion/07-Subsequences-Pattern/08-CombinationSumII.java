/**
 * Problem: Find all unique combinations summing to target where each element is used at most once
 * Difficulty: Medium
 * Pattern: Backtracking with Duplicate Skipping
 * Approach: Deduplicate via a Set after sorting for brute, or skip equal adjacent elements at the same recursion level.
 * TC: O(2^N * k)
 * SC: O(N) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class CombinationSumII {

    // Brute: collect combinations into a Set to remove duplicates
    static void helperSet(int[] arr, int idx, int target, List<Integer> cur, Set<List<Integer>> set) {
        if (target == 0) {
            set.add(new ArrayList<>(cur));
            return;
        }
        if (idx == arr.length || target < 0) {
            return;
        }
        cur.add(arr[idx]);
        helperSet(arr, idx + 1, target - arr[idx], cur, set);
        cur.remove(cur.size() - 1);
        helperSet(arr, idx + 1, target, cur, set);
    }

    static List<List<Integer>> combinationSum2Brute(int[] candidates, int target) {
        if (candidates == null || candidates.length == 0 || target <= 0) {
            return new ArrayList<>();
        }
        int[] sorted = Arrays.copyOf(candidates, candidates.length);
        Arrays.sort(sorted);
        Set<List<Integer>> set = new HashSet<>();
        helperSet(sorted, 0, target, new ArrayList<>(), set);
        return new ArrayList<>(set);
    }

    // Optimal: skip duplicate values on the same depth instead of using a Set
    static void helperOpt(int[] arr, int start, int target, List<Integer> cur, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < arr.length; i++) {
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }
            if (arr[i] > target) {
                break;
            }
            cur.add(arr[i]);
            helperOpt(arr, i + 1, target - arr[i], cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> combinationSum2Optimal(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target <= 0) {
            return res;
        }
        int[] sorted = Arrays.copyOf(candidates, candidates.length);
        Arrays.sort(sorted);
        helperOpt(sorted, 0, target, new ArrayList<>(), res);
        return res;
    }

    public static void main(String[] args) {
        int[] c = {10, 1, 2, 7, 6, 1, 5};
        System.out.println("brute: " + combinationSum2Brute(c, 8));
        System.out.println("optimal: " + combinationSum2Optimal(c, 8));
        System.out.println("dup test: " + combinationSum2Optimal(new int[]{2, 5, 2, 1, 2}, 5));
    }
}
