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

    // Better: recursive check moving inward from both ends
    static boolean helper(String s, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return helper(s, left + 1, right - 1);
    }

    static boolean isPalindromeRecursive(String s) {
        if (s == null) {
            return false;
        }
        return helper(s, 0, s.length() - 1);
    }

    // Optimal: two pointers with constant extra space
    static boolean isPalindromeOptimal(String s) {
        if (s == null) {
            return false;
        }
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("madam brute: " + isPalindromeBrute("madam"));
        System.out.println("racecar rec: " + isPalindromeRecursive("racecar"));
        System.out.println("hello opt: " + isPalindromeOptimal("hello"));
    }
}
