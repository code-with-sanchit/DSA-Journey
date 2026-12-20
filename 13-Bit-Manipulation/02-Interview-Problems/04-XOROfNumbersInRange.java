/**
 * Problem: Compute bitwise XOR of all integers in range [L..R]
 * Difficulty: Easy
 * Pattern: Mod-4 XOR Pattern
 * Approach: Loop L..R as brute, or use O(1) xor(1..R) ^ xor(1..L-1) repeating cycle mod 4.
 * TC: O(R - L) brute, O(1) optimal
 * SC: O(1)
 */

class XOROfNumbersInRange {

    // Brute: XOR every integer from l to r
    static int rangeXorBrute(int l, int r) {
        if (l > r) return 0;
        int xr = 0;
        for (int i = l; i <= r; i++) xr ^= i;
        return xr;
    }
}
