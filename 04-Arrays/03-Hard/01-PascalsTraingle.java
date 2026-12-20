/**
 * Problem: Generate the first N rows of Pascal's Triangle
 * Difficulty: Easy
 * Pattern: Combinatorics / Row Building
 * Approach: Compute each cell via nCr factorials as brute, or build each row from the previous row as optimal.
 * TC: O(N^3) brute, O(N^2) optimal
 * SC: O(N^2) for output triangle
 */

import java.util.ArrayList;
import java.util.List;

class PascalsTraingle {

    // Brute: compute C(r, c) from scratch using multiplicative formula
    static long nCr(int n, int r) {
        long res = 1;
        for (int i = 0; i < r; i++) {
            res = res * (n - i) / (i + 1);
        }
        return res;
    }

    static List<List<Integer>> generateBrute(int numRows) {
        List<List<Integer>> tri = new ArrayList<>();
        if (numRows <= 0) {
            return tri;
        }
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>();
            for (int c = 0; c <= r; c++) {
                row.add((int) nCr(r, c));
            }
            tri.add(row);
        }
        return tri;
    }

    // Optimal: compute each row entry in O(1) from previous value in same row
    static List<List<Integer>> generateOptimal(int numRows) {
        List<List<Integer>> tri = new ArrayList<>();
        if (numRows <= 0) {
            return tri;
        }
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>();
            long val = 1;
            row.add(1);
            for (int c = 1; c <= r; c++) {
                val = val * (r - c + 1) / c;
                row.add((int) val);
            }
            tri.add(row);
        }
        return tri;
    }

    public static void main(String[] args) {
        System.out.println(generateBrute(5));
        System.out.println(generateOptimal(6));
        System.out.println(generateOptimal(0));
    }
}
