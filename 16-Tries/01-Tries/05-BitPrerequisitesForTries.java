/**
 * Problem: Demonstrate core bit operations used inside binary XOR tries
 * Difficulty: Easy
 * Pattern: Bitwise Helpers
 * Approach: Check kth bit, set kth bit, and XOR two numbers using shift masks.
 * TC: O(1)
 * SC: O(1)
 */

class BitPrerequisitesForTries {

    static int getBit(int x, int bit) {
        return (x >> bit) & 1;
    }

    static int setBit(int x, int bit) {
        return x | (1 << bit);
    }

    static int xorPair(int a, int b) {
        return a ^ b;
    }

    public static void main(String[] args) {
        System.out.println("bit 2 of 6: " + getBit(6, 2));
        System.out.println("set bit 0 of 6: " + setBit(6, 0));
        System.out.println("5 ^ 3: " + xorPair(5, 3));
    }
}
