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
}
