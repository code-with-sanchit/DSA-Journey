/**
 * Problem: Find all combinations of k distinct digits (1..9) that sum to n
 * Difficulty: Medium
 * Pattern: Backtracking
 * Approach: Recurse over digits 1..9, stopping early when digit exceeds remaining target or too few digits remain.
 * TC: O(C(9, k) * k)
 * SC: O(k) recursion stack
 */

import java.util.ArrayList;
import java.util.List;

class CombinationSumIII {

    // Brute: try choosing from 1..9 and check size and sum at leaf
    static void bruteHelper(int num, int k, int target, List<Integer> cur, List<List<Integer>> res) {
        if (num == 10) {
            if (cur.size() == k && target == 0) {
                res.add(new ArrayList<>(cur));
            }
            return;
        }
        cur.add(num);
        bruteHelper(num + 1, k, target - num, cur, res);
        cur.remove(cur.size() - 1);
        bruteHelper(num + 1, k, target, cur, res);
    }

    static List<List<Integer>> combinationSum3Brute(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        if (k <= 0 || k > 9 || n <= 0) {
            return res;
        }
        bruteHelper(1, k, n, new ArrayList<>(), res);
        return res;
    }

    // Optimal: prune branches once target or count cannot succeed
    static void optHelper(int start, int k, int target, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == k) {
            if (target == 0) {
                res.add(new ArrayList<>(cur));
            }
            return;
        }
        int need = k - cur.size();
        for (int num = start; num <= 10 - need; num++) {
            if (num > target) {
                break;
            }
            cur.add(num);
            optHelper(num + 1, k, target - num, cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> combinationSum3Optimal(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        if (k <= 0 || k > 9 || n <= 0) {
            return res;
        }
        optHelper(1, k, n, new ArrayList<>(), res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("k=3,n=7: " + combinationSum3Brute(3, 7));
        System.out.println("k=3,n=9: " + combinationSum3Optimal(3, 9));
        System.out.println("k=4,n=1: " + combinationSum3Optimal(4, 1));
    }
}
