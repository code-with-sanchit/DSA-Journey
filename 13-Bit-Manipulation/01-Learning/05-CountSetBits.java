/**
 * Problem: Count the number of set (1) bits in a non-negative integer
 * Difficulty: Easy
 * Pattern: Brian Kernighan's Algorithm
 * Approach: Inspect all bits by shifting right as brute, or clear lowest set bit using n & (n - 1).
 * TC: O(log N) brute, O(setBits) optimal
 * SC: O(1)
 */

class CountSetBits {

    // Brute: check LSB and shift right
    static int countBrute(int n) {
        int cnt = 0;
        while (n != 0) {
            cnt += (n & 1);
            n >>>= 1;
        }
        return cnt;
    }

    // Optimal: Brian Kernighan removes one set bit per iteration
    static int countOptimal(int n) {
        int cnt = 0;
        while (n != 0) {
            n &= (n - 1);
            cnt++;
        }
        return cnt;
    }

    public static void main(String[] args) {
        System.out.println(countBrute(13));
        System.out.println(countOptimal(255));
        System.out.println(countOptimal(0));
    }
}
