/**
 * Problem: Generate the Nth term of the Count-and-Say sequence
 * Difficulty: Medium
 * Pattern: Run-Length Encoding Simulation
 * Approach: Starting from "1", apply run-length encoding N - 1 times.
 *           Only iterative simulation (or equivalent recursion) exists.
 * TC: O(N * L) where L is term length
 * SC: O(L)
 */

class CountAndSay {

    // Optimal: iteratively run-length encode previous term
    static String countAndSay(int n) {
        if (n <= 0) return "";
        String cur = "1";
        for (int step = 2; step <= n; step++) {
            StringBuilder next = new StringBuilder();
            int i = 0;
            while (i < cur.length()) {
                char ch = cur.charAt(i);
                int cnt = 0;
                while (i < cur.length() && cur.charAt(i) == ch) {
                    cnt++;
                    i++;
                }
                next.append(cnt).append(ch);
            }
            cur = next.toString();
        }
        return cur;
    }

    public static void main(String[] args) {
        System.out.println(countAndSay(1));
        System.out.println(countAndSay(4));
        System.out.println(countAndSay(6));
    }
}
