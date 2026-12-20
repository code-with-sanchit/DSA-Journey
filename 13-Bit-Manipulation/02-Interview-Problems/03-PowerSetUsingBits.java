/**
 * Problem: Generate all subsets of an array using bitmasking
 * Difficulty: Medium
 * Pattern: Bitmask Enumeration
 * Approach: Iterate mask from 0 to (1 << n) - 1, picking element i whenever bit i is set.
 * TC: O(N * 2^N)
 * SC: O(1) extra (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class PowerSetUsingBits {

    static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null) return res;
        int n = nums.length;
        int total = 1 << n;
        for (int mask = 0; mask < total; mask++) {
            List<Integer> cur = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) cur.add(nums[i]);
            }
            res.add(cur);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[]{1, 2, 3}));
        System.out.println(subsets(new int[]{0}));
    }
}
