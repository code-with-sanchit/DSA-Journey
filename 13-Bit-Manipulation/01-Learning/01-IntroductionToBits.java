/**
 * Problem: Demonstrate get, set, and clear operations on the ith bit (1-indexed) of an integer
 * Difficulty: Easy
 * Pattern: Bitmask Basics
 * Approach: Use shift mask 1 << (i - 1) with AND (get), OR (set), and AND NOT (clear).
 * TC: O(1)
 * SC: O(1)
 */

class IntroductionToBits {

    static int[] bitOps(int num, int i) {
        if (i <= 0 || i > 31) return new int[]{0, num, num};
        int mask = 1 << (i - 1);
        int get = ((num & mask) != 0) ? 1 : 0;
        int set = num | mask;
        int clear = num & ~mask;
        return new int[]{get, set, clear};
    }

    public static void main(String[] args) {
        int[] r = bitOps(70, 3);
        System.out.println("get=" + r[0] + " set=" + r[1] + " clear=" + r[2]);
        int[] r2 = bitOps(9, 1);
        System.out.println("get=" + r2[0] + " set=" + r2[1] + " clear=" + r2[2]);
    }
}
