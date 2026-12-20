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

    // Better: memoize start indices (0 unknown, 1 false, 2 true)
    static boolean canBreakMemo(String s, int start, Set<String> dict, byte[] dp) {
        if (start == s.length()) {
            return true;
        }
        if (dp[start] != 0) {
            return dp[start] == 2;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            if (dict.contains(s.substring(start, end)) && canBreakMemo(s, end, dict, dp)) {
                dp[start] = 2;
                return true;
            }
        }
        dp[start] = 1;
        return false;
    }

    static boolean wordBreakBetter(String s, List<String> wordDict) {
        if (s == null || wordDict == null) {
            return false;
        }
        byte[] dp = new byte[s.length()];
        return canBreakMemo(s, 0, new HashSet<>(wordDict), dp);
    }

    // Optimal: bottom-up DP marking reachable prefixes
    static boolean wordBreakOptimal(String s, List<String> wordDict) {
        if (s == null || wordDict == null) {
            return false;
        }
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(wordBreakBrute("leetcode", Arrays.asList("leet", "code")));
        System.out.println(wordBreakBetter("applepenapple", Arrays.asList("apple", "pen")));
        System.out.println(wordBreakOptimal("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat")));
    }
}
