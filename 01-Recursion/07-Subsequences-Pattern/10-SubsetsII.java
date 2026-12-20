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
}
