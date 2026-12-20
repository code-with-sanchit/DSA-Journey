/**
 * Problem: Determine if a string can be segmented into space-separated dictionary words
 * Difficulty: Medium
 * Pattern: Recursion / Dynamic Programming
 * Approach: Try every prefix recursively, memoize failing start indices, then fill a bottom-up DP array.
 * TC: O(2^N) brute, O(N^2 * maxWordLen) better/optimal (substring cost)
 * SC: O(N + dictionary size)
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class WordBreak {

    // Brute: try every matching prefix recursively
    static boolean canBreakBruteHelper(String s, int start, Set<String> dict) {
        if (start == s.length()) {
            return true;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            if (dict.contains(s.substring(start, end)) && canBreakBruteHelper(s, end, dict)) {
                return true;
            }
        }
        return false;
    }

    static boolean wordBreakBrute(String s, List<String> wordDict) {
        if (s == null || wordDict == null) {
            return false;
        }
        return canBreakBruteHelper(s, 0, new HashSet<>(wordDict));
    }
}
