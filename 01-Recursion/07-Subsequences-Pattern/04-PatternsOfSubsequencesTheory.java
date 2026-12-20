/**
 * Problem: Demonstrate the three core subsequence recursion patterns for target sum K
 * Difficulty: Medium
 * Pattern: Pick-Not-Pick Recursion
 * Approach: Print all matching subsequences, print just one using boolean early stop, and count matches.
 * TC: O(2^N)
 * SC: O(N) recursion stack
 */

import java.util.ArrayList;
import java.util.List;

class PatternsOfSubsequencesTheory {

    // Pattern 1: collect all subsequences with sum equal to k
    static void collectAll(int[] arr, int idx, int sum, int k, List<Integer> cur, List<List<Integer>> res) {
        if (idx == arr.length) {
            if (sum == k) {
                res.add(new ArrayList<>(cur));
            }
            return;
        }
        cur.add(arr[idx]);
        collectAll(arr, idx + 1, sum + arr[idx], k, cur, res);
        cur.remove(cur.size() - 1);

        collectAll(arr, idx + 1, sum, k, cur, res);
    }

    // Pattern 2: stop as soon as one matching subsequence is found
    static boolean findOne(int[] arr, int idx, int sum, int k, List<Integer> cur) {
        if (idx == arr.length) {
            return sum == k;
        }
        cur.add(arr[idx]);
        if (findOne(arr, idx + 1, sum + arr[idx], k, cur)) {
            return true;
        }
        cur.remove(cur.size() - 1);

        return findOne(arr, idx + 1, sum, k, cur);
    }
}
