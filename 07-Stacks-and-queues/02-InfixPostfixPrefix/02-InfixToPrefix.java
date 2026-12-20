/**
 * Problem: Convert an infix expression to prefix notation
 * Difficulty: Medium
 * Pattern: Reverse + Operator Stack
 * Approach: Reverse expression swapping brackets, run modified infix-to-postfix, and reverse the result.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.Stack;

class InfixToPrefix {

    static int prec(char ch) {
        if (ch == '^') return 3;
        if (ch == '*' || ch == '/') return 2;
        if (ch == '+' || ch == '-') return 1;
        return -1;
    }

    // Optimal: reverse with swapped brackets, convert, reverse output
    static String toPrefix(String exp) {
        if (exp == null || exp.isEmpty()) return "";
        StringBuilder rev = new StringBuilder();
        for (int i = exp.length() - 1; i >= 0; i--) {
            char c = exp.charAt(i);
            if (c == '(') rev.append(')');
            else if (c == ')') rev.append('(');
            else rev.append(c);
        }
        StringBuilder out = new StringBuilder();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < rev.length(); i++) {
            char c = rev.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == '(') {
                st.push(c);
            } else if (c == ')') {
                while (!st.isEmpty() && st.peek() != '(') out.append(st.pop());
                if (!st.isEmpty()) st.pop();
            } else {
                while (!st.isEmpty() && st.peek() != '('
                        && (prec(c) < prec(st.peek()) || (prec(c) == prec(st.peek()) && c == '^'))) {
                    out.append(st.pop());
                }
                st.push(c);
            }
        }
        while (!st.isEmpty()) out.append(st.pop());
        return out.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(toPrefix("(a+b)*c"));
        System.out.println(toPrefix("x+y*z/w+u"));
        System.out.println(toPrefix(""));
    }
}
