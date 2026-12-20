/**
 * Problem: Find the maximum XOR of any two elements in a non-negative integer array
 * Difficulty: Medium
 * Pattern: Binary Bitwise Trie
 * Approach: Check every pair as brute, or insert 31-bit paths into a binary trie and greedily pick opposite bits.
 * TC: O(N^2) brute, O(32 * N) optimal
 * SC: O(1) brute, O(32 * N) optimal
 */

class MaximumXOROfTwoNumbers {

    // Brute: try every pair
    static int maxXorBrute(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                best = Math.max(best, nums[i] ^ nums[j]);
            }
        }
        return best;
    }
}
