/**
 * Problem: Remove the outermost parentheses of every primitive substring in a valid parentheses string
 * Difficulty: Easy
 * Pattern: Balance Counter
 * Approach: Track depth with a stack as brute, or use a single integer depth counter as optimal.
 * TC: O(N)
 * SC: O(N) brute stack, O(1) extra optimal
 */

import java.util.Stack;

class RemoveOutermostParentheses {

    // Brute: use a stack to track open depth
    static String removeBrute(String s) {
        if (s == null || s.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                if (!st.isEmpty()) sb.append(c);
                st.push(c);
            } else {
                if (!st.isEmpty()) st.pop();
                if (!st.isEmpty()) sb.append(c);
            }
        }
        return sb.toString();
    }

    // Optimal: replace stack with integer balance counter
    static String removeOptimal(String s) {
        if (s == null || s.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        int depth = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                if (depth > 0) sb.append(c);
                depth++;
            } else {
                depth--;
                if (depth > 0) sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeBrute("(()())(())"));
        System.out.println(removeOptimal("(()())(())(()(()))"));
        System.out.println(removeOptimal("()()"));
    }
}
