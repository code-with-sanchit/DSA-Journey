/**
 * Problem: Check whether the ith bit (0-indexed) of an integer is set
 * Difficulty: Easy
 * Pattern: Bitmask Check
 * Approach: Shift mask left (n & (1 << i)) or shift n right ((n >> i) & 1).
 * TC: O(1)
 * SC: O(1)
 */

class CheckIfIthBitIsSet {

    static boolean isSetLeftShift(int n, int i) {
        if (i < 0 || i > 30) return false;
        return (n & (1 << i)) != 0;
    }

    static boolean isSetRightShift(int n, int i) {
        if (i < 0 || i > 30) return false;
        return ((n >> i) & 1) == 1;
    }

    public static void main(String[] args) {
        System.out.println(isSetLeftShift(13, 2));
        System.out.println(isSetRightShift(13, 1));
        System.out.println(isSetRightShift(4, 2));
    }
}
