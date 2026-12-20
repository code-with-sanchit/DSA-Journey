/**
 * Problem: Generate all valid combinations of n pairs of parentheses
 * Difficulty: Medium
 * Pattern: Backtracking
 * Approach: Generate all strings and validate as brute, or track open/close counts so we only build valid strings.
 * TC: O(n * 2^(2n)) brute, O(Catalan(n) * n) optimal
 * SC: O(n) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class GenerateParentheses {

    // Brute: generate all 2^(2n) strings and keep balanced ones
    static boolean isBalanced(String s) {
        int bal = 0;
        for (int i = 0; i < s.length(); i++) {
            bal += (s.charAt(i) == '(') ? 1 : -1;
            if (bal < 0) {
                return false;
            }
        }
        return bal == 0;
    }

    static void genAll(int len, StringBuilder sb, List<String> res) {
        if (sb.length() == len) {
            String s = sb.toString();
            if (isBalanced(s)) {
                res.add(s);
            }
            return;
        }
        sb.append('(');
        genAll(len, sb, res);
        sb.deleteCharAt(sb.length() - 1);

        sb.append(')');
        genAll(len, sb, res);
        sb.deleteCharAt(sb.length() - 1);
    }

    static List<String> generateBrute(int n) {
        List<String> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        genAll(2 * n, new StringBuilder(), res);
        return res;
    }

    // Optimal: only add '(' when open < n and ')' when close < open
    static void backtrack(int n, int open, int close, StringBuilder sb, List<String> res) {
        if (sb.length() == 2 * n) {
            res.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append('(');
            backtrack(n, open + 1, close, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            backtrack(n, open, close + 1, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    static List<String> generateOptimal(int n) {
        List<String> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        backtrack(n, 0, 0, new StringBuilder(), res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("n=2 brute: " + generateBrute(2));
        System.out.println("n=3 opt: " + generateOptimal(3));
        System.out.println("n=0 opt: " + generateOptimal(0));
    }
}
