/**
 * Problem: Find minimum bit flips required to convert integer start into goal
 * Difficulty: Easy
 * Pattern: XOR + Popcount
 * Approach: XOR marks every differing bit position as 1; count set bits in start ^ goal.
 * TC: O(setBits)
 * SC: O(1)
 */

class MinimumBitFlips {

    static int minBitFlips(int start, int goal) {
        int diff = start ^ goal;
        int flips = 0;
        while (diff != 0) {
            diff &= (diff - 1);
            flips++;
        }
        return flips;
    }

    public static void main(String[] args) {
        System.out.println(minBitFlips(10, 7));
        System.out.println(minBitFlips(3, 4));
        System.out.println(minBitFlips(8, 8));
    }
}
