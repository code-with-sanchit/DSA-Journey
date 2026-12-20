/**
 * Problem: Find the longest common prefix string among an array of strings
 * Difficulty: Easy
 * Pattern: Vertical Scan / Sorting Comparison
 * Approach: Compare character by character across all strings as brute, or sort and compare first/last strings.
 * TC: O(S) where S is total chars (vertical scan), O(N log N * M) sort
 * SC: O(1) extra
 */

import java.util.Arrays;

class LongestCommonPrefix {

    // Brute (vertical scan): match character index across every string
    static String lcpVertical(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String first = strs[0];
        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }
}
