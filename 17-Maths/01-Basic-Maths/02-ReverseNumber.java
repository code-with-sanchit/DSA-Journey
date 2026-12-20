/**
 * Problem: Reverse digits of a 32-bit signed integer (return 0 on overflow)
 * Difficulty: Easy
 * Pattern: Modulo Digit Extraction
 * Approach: Pop last digit with % 10 and push onto long accumulator checking 32-bit bounds.
 * TC: O(log10 N)
 * SC: O(1)
 */

class ReverseNumber {

    static int reverse(int x) {
        long rev = 0;
        while (x != 0) {
            rev = rev * 10 + (x % 10);
            x /= 10;
            if (rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) return 0;
        }
        return (int) rev;
    }

    public static void main(String[] args) {
        System.out.println(reverse(123));
        System.out.println(reverse(-120));
        System.out.println(reverse(1534236469));
    }
}
