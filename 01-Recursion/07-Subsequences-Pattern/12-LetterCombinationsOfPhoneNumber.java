/**
 * Problem: Return all letter combinations represented by a phone digit string (digits 2-9)
 * Difficulty: Medium
 * Pattern: Backtracking / BFS Expansion
 * Approach: Expand iteratively with a list or build strings recursively using a digit-to-letters map.
 * TC: O(n * 4^n)
 * SC: O(n) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class LetterCombinationsOfPhoneNumber {

    static final String[] MAP = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    // Brute (iterative expansion): build combinations digit by digit
    static List<String> combinationsIterative(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return res;
        }
        res.add("");
        for (int i = 0; i < digits.length(); i++) {
            int d = digits.charAt(i) - '0';
            if (d < 2 || d > 9) {
                return new ArrayList<>();
            }
            String letters = MAP[d];
            List<String> next = new ArrayList<>();
            for (String prefix : res) {
                for (int j = 0; j < letters.length(); j++) {
                    next.add(prefix + letters.charAt(j));
                }
            }
            res = next;
        }
        return res;
    }
}
