/**
 * Problem: Convert a prefix expression to parenthesized infix notation
 * Difficulty: Medium
 * Pattern: Operand Stack (Reverse Scan)
 * Approach: Scan right-to-left pushing operands; on operator pop left then right and push "(" + left + op + right + ")".
 * TC: O(N)
 * SC: O(N)
 */

import java.util.Stack;

class PrefixToInfix {

    // Optimal: traverse backwards combining top two operands
    static String toInfix(String exp) {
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
                st.push("(" + left + c + right + ")");
            }
        }
        return st.isEmpty() ? "" : st.pop();
    }

    public static void main(String[] args) {
        System.out.println(toInfix("*+abc"));
        System.out.println(toInfix("*-a/bc-/akl"));
        System.out.println(toInfix(""));
    }
}
