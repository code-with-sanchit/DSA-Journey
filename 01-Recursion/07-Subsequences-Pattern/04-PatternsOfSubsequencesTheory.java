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

    // Pattern 3: return left count plus right count
    static int countAll(int[] arr, int idx, int sum, int k) {
        if (idx == arr.length) {
            return (sum == k) ? 1 : 0;
        }
        int take = countAll(arr, idx + 1, sum + arr[idx], k);
        int skip = countAll(arr, idx + 1, sum, k);
        return take + skip;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1};
        int k = 2;
        List<List<Integer>> all = new ArrayList<>();
        collectAll(arr, 0, 0, k, new ArrayList<>(), all);
        System.out.println("all: " + all);

        List<Integer> one = new ArrayList<>();
        findOne(arr, 0, 0, k, one);
        System.out.println("one: " + one);

        System.out.println("count: " + countAll(arr, 0, 0, k));
    }
}
