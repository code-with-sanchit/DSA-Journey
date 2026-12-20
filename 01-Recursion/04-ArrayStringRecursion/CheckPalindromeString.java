/**
 * Problem: Check if a given string is a palindrome
 * Difficulty: Easy
 * Pattern: Two Pointers / Recursion
 * Approach: Reverse the string and compare, recurse inward, or use two pointers in place.
 * TC: O(N)
 * SC: O(N) brute/better, O(1) optimal
 */

class CheckPalindromeString {

    // Brute: build reversed string and compare
    static boolean isPalindromeBrute(String s) {
        if (s == null) {
            return false;
        }
        StringBuilder rev = new StringBuilder(s).reverse();
        return s.equals(rev.toString());
    }
}
