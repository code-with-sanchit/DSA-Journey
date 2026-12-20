/**
 * Problem: Check whether an integer is odd using bitwise AND
 * Difficulty: Easy
 * Pattern: Parity Bit Check
 * Approach: Least significant bit is 1 iff number is odd.
 * TC: O(1)
 * SC: O(1)
 */

class CheckIfNumberIsOdd {

    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    public static void main(String[] args) {
        System.out.println(isOdd(7));
        System.out.println(isOdd(12));
        System.out.println(isOdd(-3));
    }
}
