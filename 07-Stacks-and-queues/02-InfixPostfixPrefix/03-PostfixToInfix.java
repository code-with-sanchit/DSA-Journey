/**
 * Problem: Convert a postfix expression to parenthesized infix notation
 * Difficulty: Medium
 * Pattern: Operand Stack
 * Approach: Scan left-to-right pushing operands; on operator pop t1, t2 and push "(" + t2 + op + t1 + ")".
 * TC: O(N^2) due to string concatenation
 * SC: O(N)
 */

import java.util.Stack;

class PostfixToInfix {

    // Optimal: build parenthesized expression using string stack
    static String toInfix(String exp) {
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
                st.push("(" + left + c + right + ")");
            }
        }
        return st.isEmpty() ? "" : st.pop();
    }

    public static void main(String[] args) {
        System.out.println(toInfix("ab*c+"));
        System.out.println(toInfix("pq+mn-*"));
        System.out.println(toInfix(""));
    }
}
