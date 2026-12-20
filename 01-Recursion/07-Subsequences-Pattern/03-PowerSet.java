/**
 * Problem: Generate the power set (all subsets) of an array
 * Difficulty: Medium
 * Pattern: Bitmask / Backtracking
 * Approach: Use bitmask enumeration or pick/not-pick recursion to collect all 2^n subsets.
 * TC: O(n * 2^n)
 * SC: O(n) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class PowerSet {

    // Brute (iterative bitmask): test every mask from 0 to 2^n - 1
    static List<List<Integer>> subsetsBitmask(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null) {
            return res;
        }
        int n = nums.length;
        int total = 1 << n;
        for (int mask = 0; mask < total; mask++) {
            List<Integer> cur = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    cur.add(nums[i]);
                }
            }
            res.add(cur);
        }
        return res;
    }

    // Optimal (backtracking pick/not-pick): avoids bit width limit of 31
    static void helper(int[] nums, int idx, List<Integer> cur, List<List<Integer>> res) {
        if (idx == nums.length) {
            res.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[idx]);
        helper(nums, idx + 1, cur, res);
        cur.remove(cur.size() - 1);

        helper(nums, idx + 1, cur, res);
    }

    static List<List<Integer>> subsetsRecursive(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null) {
            return res;
        }
        helper(nums, 0, new ArrayList<>(), res);
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        System.out.println("bitmask: " + subsetsBitmask(nums));
        System.out.println("recursive: " + subsetsRecursive(nums));
        System.out.println("empty: " + subsetsRecursive(new int[0]));
    }
}
