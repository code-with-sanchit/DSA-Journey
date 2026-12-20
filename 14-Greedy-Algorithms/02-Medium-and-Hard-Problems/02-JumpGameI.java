/**
 * Problem: Determine if last index is reachable where arr[i] is max jump length from index i
 * Difficulty: Medium
 * Pattern: Greedy Farthest Reach
 * Approach: Track farthest reachable index; return false if current index ever exceeds farthest.
 * TC: O(N)
 * SC: O(1)
 */

class JumpGameI {

    static boolean canJump(int[] nums) {
        if (nums == null || nums.length <= 1) return true;
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) return false;
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) return true;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(canJump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(canJump(new int[]{3, 2, 1, 0, 4}));
    }
}
