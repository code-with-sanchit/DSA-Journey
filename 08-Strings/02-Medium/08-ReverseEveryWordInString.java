/**
 * Problem: Reverse the characters inside each word while keeping word order intact
 * Difficulty: Easy
 * Pattern: Two Pointers In-Place Word Flip
 * Approach: Split and reverse each word as brute, or reverse word ranges in a single char array pass.
 * TC: O(N)
 * SC: O(N)
 */

class ReverseEveryWordInString {

    // Brute: split on spaces and reverse each token
    static String reverseWordsBrute(String s) {
        if (s == null || s.isEmpty()) return "";
        String[] parts = s.split(" ", -1);
        for (int i = 0; i < parts.length; i++) {
            parts[i] = new StringBuilder(parts[i]).reverse().toString();
        }
        return String.join(" ", parts);
    }
}
