/**
 * Problem: Compute LIS length in O(N log N) using patience sorting tails array
 * Difficulty: Medium
 * Pattern: Binary Search Lower Bound
 * Approach: Replace first tail >= x using binary search, or append x if greater than all tails.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;

class LISUsingBinarySearch {

    static int lisLength(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        List<Integer> tails = new ArrayList<>();
        for (int x : nums) {
            int l = 0, r = tails.size();
            while (l < r) {
                int m = l + (r - l) / 2;
                if (tails.get(m) < x) l = m + 1;
                else r = m;
            }
            if (l == tails.size()) tails.add(x);
            else tails.set(l, x);
        }
        return tails.size();
    }

    public static void main(String[] args) {
        System.out.println(lisLength(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        System.out.println(lisLength(new int[]{7, 7, 7, 7}));
    }
}
