/**
 * Problem: Generate all binary strings of length n with no consecutive 1s
 * Difficulty: Medium
 * Pattern: Backtracking / Pick-Not-Pick
 * Approach: Generate all binary strings and filter as brute, or prune adding 1 when previous char is 1.
 * TC: O(n * 2^n) brute, O(n * F(n)) optimal where F is Fibonacci count
 * SC: O(n) recursion stack (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class GenerateBinaryStringsWithoutConsecutiveOnes {

    // Brute: generate all 2^n strings and keep valid ones
    static void genAll(int n, StringBuilder sb, List<String> res) {
        if (sb.length() == n) {
            String s = sb.toString();
            if (!s.contains("11")) {
                res.add(s);
            }
            return;
        }
        sb.append('0');
        genAll(n, sb, res);
        sb.deleteCharAt(sb.length() - 1);

        sb.append('1');
        genAll(n, sb, res);
        sb.deleteCharAt(sb.length() - 1);
    }

    static List<String> generateBrute(int n) {
        List<String> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        genAll(n, new StringBuilder(), res);
        return res;
    }

    // Optimal: skip adding '1' right after another '1'
    static void genPruned(int n, char prev, StringBuilder sb, List<String> res) {
        if (sb.length() == n) {
            res.add(sb.toString());
            return;
        }
        sb.append('0');
        genPruned(n, '0', sb, res);
        sb.deleteCharAt(sb.length() - 1);

        if (prev != '1') {
            sb.append('1');
            genPruned(n, '1', sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    static List<String> generateOptimal(int n) {
        List<String> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        genPruned(n, '0', new StringBuilder(), res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("n=3 brute: " + generateBrute(3));
        System.out.println("n=3 opt: " + generateOptimal(3));
        System.out.println("n=4 opt: " + generateOptimal(4));
    }
}
