/**
 * Problem: Find length of longest substring containing at most K distinct characters
 * Difficulty: Medium
 * Pattern: Variable Sliding Window + Frequency Map
 * Approach: Expand right adding characters; shrink left while map size exceeds K.
 * TC: O(N)
 * SC: O(K)
 */

import java.util.HashMap;
import java.util.Map;

class LongestSubstringWithAtMostKDistinctCharacters {

    static int longestKDistinct(String s, int k) {
        if (s == null || s.isEmpty() || k <= 0) return 0;
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            if (freq.size() > k) {
                char lc = s.charAt(left++);
                int cnt = freq.get(lc) - 1;
                if (cnt == 0) freq.remove(lc);
                else freq.put(lc, cnt);
            }
            if (freq.size() <= k) best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestKDistinct("aaabbccd", 2));
        System.out.println(longestKDistinct("eceba", 2));
        System.out.println(longestKDistinct("aa", 1));
    }
}
