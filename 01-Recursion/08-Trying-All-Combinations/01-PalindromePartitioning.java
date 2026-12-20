/**
 * Problem: Partition a string so that every substring in the partition is a palindrome
 * Difficulty: Medium
 * Pattern: Backtracking + DP Precomputation
 * Approach: Check palindrome on each slice directly, or precompute a boolean palindrome table first.
 * TC: O(n * 2^n)
 * SC: O(n^2) with DP table, O(n) without
 */

import java.util.ArrayList;
import java.util.List;

class PalindromePartitioning {

    // Brute: check palindrome inside each recursive step
    static boolean isPal(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                return false;
            }
        }
        return true;
    }

    static void partBrute(String s, int start, List<String> cur, List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPal(s, start, end)) {
                cur.add(s.substring(start, end + 1));
                partBrute(s, end + 1, cur, res);
                cur.remove(cur.size() - 1);
            }
        }
    }

    static List<List<String>> partitionBrute(String s) {
        List<List<String>> res = new ArrayList<>();
        if (s == null || s.isEmpty()) {
            return res;
        }
        partBrute(s, 0, new ArrayList<>(), res);
        return res;
    }
}
