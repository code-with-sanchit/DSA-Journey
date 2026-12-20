/**
 * Problem: Check whether an integer is a palindrome
 * Difficulty: Easy
 * Pattern: Reverse Half Digits
 * Approach: Reverse full number as brute, or reverse only the second half to avoid overflow.
 * TC: O(log10 N)
 * SC: O(1)
 */

class PalindromeNumber {

    // Brute: reverse entire number and compare
    static boolean isPalBrute(int x) {
        if (x < 0) return false;
        long rev = 0, tmp = x;
        while (tmp > 0) { rev = rev * 10 + tmp % 10; tmp /= 10; }
        return rev == x;
    }
}
