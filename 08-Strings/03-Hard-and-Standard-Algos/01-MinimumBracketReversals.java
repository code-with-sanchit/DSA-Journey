/**
 * Problem: Find minimum bracket reversals to balance a string of '(' and ')' (or -1 if impossible)
 * Difficulty: Medium
 * Pattern: Stack / Open-Close Counting
 * Approach: Cancel matched pairs using a stack as brute, or count unmatched opens/closes in O(1) space.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Stack;

class MinimumBracketReversals {

    // Brute: cancel valid pairs with a stack then compute ceil(open/2) + ceil(close/2)
    static int minReversalsBrute(String s) {
        if (s == null || s.length() % 2 != 0) return -1;
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ')' && !st.isEmpty() && st.peek() == '(') st.pop();
            else st.push(c);
        }
        int open = 0, close = 0;
        while (!st.isEmpty()) {
            if (st.pop() == '(') open++;
            else close++;
        }
        return (open + 1) / 2 + (close + 1) / 2;
    }

    // Optimal: track unmatched open and close counts directly in O(1) space
    static int minReversalsOptimal(String s) {
        if (s == null || s.length() % 2 != 0) return -1;
        int open = 0, close = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                close++;
            }
        }
        return (open + 1) / 2 + (close + 1) / 2;
    }

    public static void main(String[] args) {
        System.out.println(minReversalsBrute("}{{}}{{{".replace('{', '(').replace('}', ')')));
        System.out.println(minReversalsOptimal("))(("));
        System.out.println(minReversalsOptimal("(()"));
    }
}
