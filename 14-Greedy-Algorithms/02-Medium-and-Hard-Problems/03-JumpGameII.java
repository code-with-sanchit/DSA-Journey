/**
 * Problem: Find minimum number of jumps required to reach the last index
 * Difficulty: Medium
 * Pattern: Greedy BFS Window
 * Approach: Expand current jump layer [0..curEnd] updating farthest; increment jumps when crossing curEnd.
 * TC: O(N)
 * SC: O(1)
 */

class JumpGameII {

    static int jump(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int jumps = 0, curEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == curEnd) {
                jumps++;
                curEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(jump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(jump(new int[]{2, 3, 0, 1, 4}));
    }
}
