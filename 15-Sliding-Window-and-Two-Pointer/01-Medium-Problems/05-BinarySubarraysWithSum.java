/**
 * Problem: Count non-empty subarrays in a binary array whose sum equals goal
 * Difficulty: Medium
 * Pattern: Sliding Window (atMost(goal) - atMost(goal - 1))
 * Approach: Prefix sum map as better, or difference of two O(1)-space sliding windows as optimal.
 * TC: O(N)
 * SC: O(N) better, O(1) optimal
 */

import java.util.HashMap;
import java.util.Map;

class BinarySubarraysWithSum {

    // Better: prefix sum frequency HashMap
    static int countMap(int[] nums, int goal) {
        if (nums == null || nums.length == 0) return 0;
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int sum = 0, count = 0;
        for (int num : nums) {
            sum += num;
            count += freq.getOrDefault(sum - goal, 0);
            freq.put(sum, freq.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    // Optimal O(1) space: atMost(goal) - atMost(goal - 1)
    static int atMost(int[] nums, int goal) {
        if (goal < 0) return 0;
        int left = 0, sum = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > goal) sum -= nums[left++];
            total += (right - left + 1);
        }
        return total;
    }

    static int countOptimal(int[] nums, int goal) {
        if (nums == null || nums.length == 0 || goal < 0) return 0;
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    public static void main(String[] args) {
        System.out.println(countMap(new int[]{1, 0, 1, 0, 1}, 2));
        System.out.println(countOptimal(new int[]{0, 0, 0, 0, 0}, 0));
    }
}
