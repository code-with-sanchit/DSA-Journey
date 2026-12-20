/**
 * Problem: Check if two strings are anagrams of each other
 * Difficulty: Easy
 * Pattern: Character Frequency Counting
 * Approach: Sort both char arrays as brute, or cancel counts in a single 256-slot array as optimal.
 * TC: O(N log N) brute, O(N) optimal
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Arrays;

class ValidAnagram {

    // Brute: sort both strings and compare
    static boolean isAnagramSort(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) return false;
        char[] a = s.toCharArray(), b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
}
