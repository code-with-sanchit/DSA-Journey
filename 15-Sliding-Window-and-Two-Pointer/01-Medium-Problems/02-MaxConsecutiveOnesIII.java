/**
 * Problem: Max consecutive 1s in binary array after flipping at most K zeros
 * Difficulty: Medium
 * Pattern: Variable Sliding Window
 * Approach: Nested zero-counting scan as brute, or expand right / shrink left when zeros > K as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1)
 */

class MaxConsecutiveOnesIII {

    // Brute: try every start index counting zeros allowed
    static int longestOnesBrute(int[] nums, int k) {
        if (nums == null || nums.length == 0) return 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            int zeros = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == 0) zeros++;
                if (zeros > k) break;
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
}
