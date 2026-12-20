/**
 * Problem: Set the rightmost unset (0) bit and clear the rightmost set (1) bit
 * Difficulty: Easy
 * Pattern: Bitwise Masks
 * Approach: n | (n + 1) sets rightmost 0 bit; n & (n - 1) clears rightmost 1 bit.
 * TC: O(1)
 * SC: O(1)
 */

class SetOrUnsetRightmostUnsetBit {

    static int setRightmostUnset(int n) {
        return n | (n + 1);
    }
}
