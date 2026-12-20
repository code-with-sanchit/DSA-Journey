/**
 * Problem: Find longest word chain where each word inserts exactly one character into previous word
 * Difficulty: Medium
 * Pattern: Sort by Length + LIS DP
 * Approach: Sort words by length ascending and run LIS using one-char-insertion predecessor check.
 * TC: O(N^2 * L)
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Comparator;

class LongestStringChain {

    static boolean isPred(String shortW, String longW) {
        if (longW.length() != shortW.length() + 1) return false;
        int i = 0, j = 0;
        while (j < longW.length()) {
            if (i < shortW.length() && shortW.charAt(i) == longW.charAt(j)) i++;
            j++;
        }
        return i == shortW.length();
    }

    static int longestStrChain(String[] words) {
        if (words == null || words.length == 0) return 0;
        String[] w = Arrays.copyOf(words, words.length);
        Arrays.sort(w, Comparator.comparingInt(String::length));
        int n = w.length, best = 1;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isPred(w[j], w[i])) dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestStrChain(new String[]{"a", "b", "ba", "bca", "bda", "bdca"}));
        System.out.println(longestStrChain(new String[]{"xbc", "pcxbcf", "xb", "cxbc", "pcxbc"}));
    }
}
