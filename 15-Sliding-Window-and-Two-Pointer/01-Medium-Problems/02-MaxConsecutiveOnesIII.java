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

    // Optimal: shrink left side only while window holds more than k zeros
    static int longestOnesOptimal(int[] nums, int k) {
        if (nums == null || nums.length == 0) return 0;
        int left = 0, zeros = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;
            if (zeros > k) {
                if (nums[left++] == 0) zeros--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestOnesBrute(new int[]{1,1,1,0,0,0,1,1,1,1,0}, 2));
        System.out.println(longestOnesOptimal(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1}, 3));
    }
}
