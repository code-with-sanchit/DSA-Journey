/**
 * Problem: Find the celebrity (known by everyone, knows nobody) from an N x N matrix M
 * Difficulty: Medium
 * Pattern: Two-Pointer Elimination
 * Approach: Check in/out degree for each person as brute, or eliminate one candidate per comparison with two pointers.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1)
 */

class CelebrityProblem {

    // Brute: check if person i knows nobody and everyone else knows i
    static int celebrityBrute(int[][] m) {
        if (m == null || m.length == 0) return -1;
        int n = m.length;
        for (int i = 0; i < n; i++) {
            boolean ok = true;
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                if (m[i][j] == 1 || m[j][i] == 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) return i;
        }
        return -1;
    }

    // Optimal: two pointers narrow to one candidate, then verify in O(N)
    static int celebrityOptimal(int[][] m) {
        if (m == null || m.length == 0) return -1;
        int n = m.length;
        int top = 0, bottom = n - 1;
        while (top < bottom) {
            if (m[top][bottom] == 1) top++;
            else bottom--;
        }
        int cand = top;
        for (int i = 0; i < n; i++) {
            if (i == cand) continue;
            if (m[cand][i] == 1 || m[i][cand] == 0) return -1;
        }
        return cand;
    }

    public static void main(String[] args) {
        int[][] m1 = {{0, 1, 0}, {0, 0, 0}, {0, 1, 0}};
        System.out.println(celebrityBrute(m1));
        System.out.println(celebrityOptimal(m1));
        System.out.println(celebrityOptimal(new int[][]{{0, 1}, {1, 0}}));
    }
}
