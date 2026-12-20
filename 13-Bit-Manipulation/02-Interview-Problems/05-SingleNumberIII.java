/**
 * Problem: Find the two numbers appearing once when all other numbers appear twice
 * Difficulty: Medium
 * Pattern: XOR Rightmost Set Bit Partition
 * Approach: XOR all elements to get a ^ b, isolate rightmost differing bit, and split numbers into two XOR buckets.
 * TC: O(N)
 * SC: O(1)
 */

import java.util.Arrays;

class SingleNumberIII {

    static int[] singleNumbers(int[] nums) {
        if (nums == null || nums.length < 2) return new int[]{-1, -1};
        int xorAll = 0;
        for (int num : nums) xorAll ^= num;
        int diffBit = xorAll & -xorAll;
        int bucket1 = 0, bucket2 = 0;
        for (int num : nums) {
            if ((num & diffBit) != 0) bucket1 ^= num;
            else bucket2 ^= num;
        }
        return (bucket1 < bucket2) ? new int[]{bucket1, bucket2} : new int[]{bucket2, bucket1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(singleNumbers(new int[]{1, 2, 1, 3, 2, 5})));
        System.out.println(Arrays.toString(singleNumbers(new int[]{-1, 0})));
    }
}
