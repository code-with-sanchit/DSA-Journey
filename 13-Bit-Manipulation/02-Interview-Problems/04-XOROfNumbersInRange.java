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

    // Optimal O(1): prefix XOR from 1..n follows cycle mod 4
    static int xor1ToN(int n) {
        if (n <= 0) return 0;
        int rem = n % 4;
        if (rem == 0) return n;
        if (rem == 1) return 1;
        if (rem == 2) return n + 1;
        return 0;
    }

    static int rangeXorOptimal(int l, int r) {
        if (l > r) return 0;
        return xor1ToN(r) ^ xor1ToN(l - 1);
    }

    public static void main(String[] args) {
        System.out.println(rangeXorBrute(4, 8));
        System.out.println(rangeXorOptimal(4, 8));
        System.out.println(rangeXorOptimal(1, 100));
    }
}
