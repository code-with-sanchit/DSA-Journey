/**
 * Problem: Length of the longest substring without repeating characters
 * Difficulty: Medium
 * Pattern: Sliding Window + Last Seen Index
 * Approach: Check every substring as brute, or jump left pointer past last seen index as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) fixed ASCII table
 */

import java.util.Arrays;

class LongestSubstringWithoutRepeatingCharacters {

    // Brute: expand from every start until hitting a repeated char
    static int lengthBrute(String s) {
        if (s == null || s.isEmpty()) return 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[256];
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                if (seen[c]) break;
                seen[c] = true;
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
}
