/**
 * Problem: Find the single number appearing once while every other number appears twice
 * Difficulty: Easy
 * Pattern: XOR Cancellation
 * Approach: XOR all elements; duplicate pairs cancel out leaving only the unique value.
 * TC: O(N)
 * SC: O(1)
 */

class SingleNumberI {

    static int singleNumber(int[] nums) {
        if (nums == null || nums.length == 0) return -1;
        int xr = 0;
        for (int num : nums) xr ^= num;
        return xr;
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{4, 1, 2, 1, 2}));
        System.out.println(singleNumber(new int[]{2, 2, 1}));
        System.out.println(singleNumber(new int[]{9}));
    }
}
