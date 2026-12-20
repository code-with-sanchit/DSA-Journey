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

    // Optimal: increment for s and decrement for t in fixed array
    static boolean isAnagramOptimal(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) return false;
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
            freq[t.charAt(i)]--;
        }
        for (int c : freq) {
            if (c != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagramSort("anagram", "nagaram"));
        System.out.println(isAnagramOptimal("rat", "car"));
        System.out.println(isAnagramOptimal("listen", "silent"));
    }
}
