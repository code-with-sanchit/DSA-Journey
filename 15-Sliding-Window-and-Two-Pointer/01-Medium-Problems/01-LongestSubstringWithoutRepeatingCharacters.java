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

    // Optimal: jump left pointer straight to lastIndex[c] + 1
    static int lengthOptimal(String s) {
        if (s == null || s.isEmpty()) return 0;
        int[] last = new int[256];
        Arrays.fill(last, -1);
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (last[c] >= left) left = last[c] + 1;
            last[c] = right;
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthBrute("abcabcbb"));
        System.out.println(lengthOptimal("bbbbb"));
        System.out.println(lengthOptimal("pwwkew"));
    }
}
