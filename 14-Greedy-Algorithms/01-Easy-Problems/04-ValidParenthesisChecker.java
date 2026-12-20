/**
 * Problem: Check if a string of '(', ')', and wildcard '*' can be a valid parenthesis string
 * Difficulty: Medium
 * Pattern: Greedy Range Tracking [minOpen, maxOpen]
 * Approach: Maintain minimum and maximum possible unmatched '(' count; clamp minOpen at 0, fail if maxOpen < 0.
 * TC: O(N)
 * SC: O(1)
 */

class ValidParenthesisChecker {

    static boolean checkValidString(String s) {
        if (s == null || s.isEmpty()) return true;
        int minOpen = 0, maxOpen = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                minOpen++;
                maxOpen++;
            } else if (c == ')') {
                minOpen--;
                maxOpen--;
            } else {
                minOpen--;
                maxOpen++;
            }
            if (maxOpen < 0) return false;
            if (minOpen < 0) minOpen = 0;
        }
        return minOpen == 0;
    }

    public static void main(String[] args) {
        System.out.println(checkValidString("(*)"));
        System.out.println(checkValidString("(*))"));
        System.out.println(checkValidString(")*("));
    }
}
