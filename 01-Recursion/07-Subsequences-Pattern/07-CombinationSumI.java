/**
 * Problem: Find all unique combinations summing to target where each candidate may be reused
 * Difficulty: Medium
 * Pattern: Backtracking (Unbounded Pick-Not-Pick)
 * Approach: Explore picking the same index again or moving forward; sorting allows early break on overshoot.
 * TC: O(2^T * k) where T is target and k is average combination length
 * SC: O(T) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class CombinationSumI {

    // Brute: standard pick (stay at idx) and not-pick (advance idx)
    static void helper(int[] arr, int idx, int target, List<Integer> cur, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (idx == arr.length) {
            return;
        }
        if (arr[idx] <= target) {
            cur.add(arr[idx]);
            helper(arr, idx, target - arr[idx], cur, res);
            cur.remove(cur.size() - 1);
        }
        helper(arr, idx + 1, target, cur, res);
    }

    static List<List<Integer>> combinationSumBrute(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target <= 0) {
            return res;
        }
        helper(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    // Optimal: sort candidates so loop can break early when value exceeds remaining target
    static void helperSorted(int[] arr, int start, int target, List<Integer> cur, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < arr.length; i++) {
            if (arr[i] > target) {
                break;
            }
            cur.add(arr[i]);
            helperSorted(arr, i, target - arr[i], cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> combinationSumOptimal(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (candidates == null || candidates.length == 0 || target <= 0) {
            return res;
        }
        int[] sorted = Arrays.copyOf(candidates, candidates.length);
        Arrays.sort(sorted);
        helperSorted(sorted, 0, target, new ArrayList<>(), res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(combinationSumBrute(new int[]{2, 3, 6, 7}, 7));
        System.out.println(combinationSumOptimal(new int[]{2, 3, 5}, 8));
        System.out.println(combinationSumOptimal(new int[]{2}, 1));
    }
}
