/**
 * Problem: Maximize loot from circular street of houses without robbing two adjacent houses
 * Difficulty: Medium
 * Pattern: Circular 1D DP Split
 * Approach: First and last house cannot both be robbed, so take max(rob[0..n-2], rob[1..n-1]).
 * TC: O(N)
 * SC: O(1)
 */

class HouseRobber {

    static int robRange(int[] nums, int l, int r) {
        int prev2 = 0, prev1 = 0;
        for (int i = l; i <= r; i++) {
            int cur = Math.max(nums[i] + prev2, prev1);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    static int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, nums.length - 1));
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{2, 3, 2}));
        System.out.println(rob(new int[]{1, 2, 3, 1}));
        System.out.println(rob(new int[]{5}));
    }
}
