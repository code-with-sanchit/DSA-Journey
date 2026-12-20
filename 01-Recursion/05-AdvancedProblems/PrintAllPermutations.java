/**
 * Problem: Generate all permutations of an array of distinct integers
 * Difficulty: Medium
 * Pattern: Backtracking
 * Approach: First use a visited array to build each permutation, then swap in place to avoid extra tracking space.
 * TC: O(N! * N)
 * SC: O(N) extra for visited array, O(1) extra for swapping (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class PrintAllPermutations {

    // Brute: track used indices with a boolean array
    static void permVisitedHelper(int[] arr, boolean[] used, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == arr.length) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {
                used[i] = true;
                cur.add(arr[i]);
                permVisitedHelper(arr, used, cur, res);
                cur.remove(cur.size() - 1);
                used[i] = false;
            }
        }
    }

    static List<List<Integer>> permutationsWithVisited(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        permVisitedHelper(arr, new boolean[arr.length], new ArrayList<>(), res);
        return res;
    }
}
