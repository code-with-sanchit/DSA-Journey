/**
 * Problem: Convert a postfix expression to prefix notation
 * Difficulty: Medium
 * Pattern: Operand Stack
 * Approach: Scan left-to-right; on operator pop right then left and push op + left + right.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.Stack;

class PostfixToPrefix {

    // Optimal: stack combination left-to-right
    static String toPrefix(String exp) {
        if (exp == null || exp.isEmpty()) return "";
        Stack<String> st = new Stack<>();
        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                st.push(String.valueOf(c));
            } else {
                if (st.size() < 2) return "";
                String right = st.pop();
                String left = st.pop();
                st.push(c + left + right);
            }
        }
        return st.isEmpty() ? "" : st.pop();
    }

    public static void main(String[] args) {
        System.out.println(toPrefix("ab+cd-*"));
        System.out.println(toPrefix("abc/-ak/l-*"));
        System.out.println(toPrefix(""));
    }
}
