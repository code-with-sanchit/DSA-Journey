/**
 * Problem: Insert +, -, or * between digits so the resulting expression evaluates to target
 * Difficulty: Hard
 * Pattern: Backtracking with Operator Precedence
 * Approach: Track current evaluated total and last signed term so multiplication undoes previous addition/subtraction.
 *           Only backtracking enumerates all valid expressions.
 * TC: O(N * 4^N)
 * SC: O(N) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class ExpressionAddOperators {

    // Backtracking: keep prev value so '*' respects precedence without re-parsing
    static void dfs(String num, int target, int idx, long eval, long prev, StringBuilder expr, List<String> res) {
        if (idx == num.length()) {
            if (eval == target) {
                res.add(expr.toString());
            }
            return;
        }
        int len = expr.length();
        long cur = 0;
        for (int i = idx; i < num.length(); i++) {
            if (i > idx && num.charAt(idx) == '0') {
                break;
            }
            cur = cur * 10 + (num.charAt(i) - '0');
            if (idx == 0) {
                expr.append(cur);
                dfs(num, target, i + 1, cur, cur, expr, res);
                expr.setLength(len);
            } else {
                expr.append('+').append(cur);
                dfs(num, target, i + 1, eval + cur, cur, expr, res);
                expr.setLength(len);

                expr.append('-').append(cur);
                dfs(num, target, i + 1, eval - cur, -cur, expr, res);
                expr.setLength(len);

                expr.append('*').append(cur);
                dfs(num, target, i + 1, eval - prev + prev * cur, prev * cur, expr, res);
                expr.setLength(len);
            }
        }
    }

    static List<String> addOperators(String num, int target) {
        List<String> res = new ArrayList<>();
        if (num == null || num.isEmpty()) {
            return res;
        }
        dfs(num, target, 0, 0L, 0L, new StringBuilder(), res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("123 -> 6: " + addOperators("123", 6));
        System.out.println("232 -> 8: " + addOperators("232", 8));
        System.out.println("105 -> 5: " + addOperators("105", 5));
    }
}
