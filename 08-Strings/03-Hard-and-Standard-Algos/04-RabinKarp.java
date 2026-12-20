/**
 * Problem: Find all starting indices where pattern occurs in text using Rabin-Karp
 * Difficulty: Hard
 * Pattern: Rolling Hash Pattern Matching
 * Approach: Naive character match as brute, or slide a rolling hash verifying exact match on hash collision.
 * TC: O(N * M) brute/worst, O(N + M) average optimal
 * SC: O(1) extra
 */

import java.util.ArrayList;
import java.util.List;

class RabinKarp {

    // Brute: compare pattern at every shift
    static List<Integer> searchBrute(String text, String pat) {
        List<Integer> res = new ArrayList<>();
        if (text == null || pat == null || pat.isEmpty() || pat.length() > text.length()) return res;
        int n = text.length(), m = pat.length();
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && text.charAt(i + j) == pat.charAt(j)) j++;
            if (j == m) res.add(i);
        }
        return res;
    }
}
