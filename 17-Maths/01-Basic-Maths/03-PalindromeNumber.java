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

    // Optimal: reverse only half the digits
    static boolean isPalOptimal(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int rev = 0;
        while (x > rev) {
            rev = rev * 10 + x % 10;
            x /= 10;
        }
        return x == rev || x == rev / 10;
    }

    public static void main(String[] args) {
        System.out.println(isPalBrute(121));
        System.out.println(isPalOptimal(-121));
        System.out.println(isPalOptimal(1221));
    }
}
