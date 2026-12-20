/**
 * Problem: Convert a prefix expression to postfix notation
 * Difficulty: Medium
 * Pattern: Operand Stack (Reverse Scan)
 * Approach: Scan right-to-left; on operator pop left then right and push left + right + op.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.Stack;

class PrefixToPostfix {

    // Optimal: scan right-to-left combining left + right + op
    static String toPostfix(String exp) {
        if (exp == null || exp.isEmpty()) return "";
        Stack<String> st = new Stack<>();
        for (int i = exp.length() - 1; i >= 0; i--) {
            char c = exp.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                st.push(String.valueOf(c));
            } else {
                if (st.size() < 2) return "";
                String left = st.pop();
                String right = st.pop();
                st.push(left + right + c);
            }
        }
        return st.isEmpty() ? "" : st.pop();
    }

    public static void main(String[] args) {
        System.out.println(toPostfix("*+pq-mn"));
        System.out.println(toPostfix("/-ab*+def"));
        System.out.println(toPostfix(""));
    }
}
