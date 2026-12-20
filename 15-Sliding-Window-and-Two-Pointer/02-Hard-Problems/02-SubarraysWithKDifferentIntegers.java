/**
 * Problem: Count contiguous subarrays containing exactly K distinct integers
 * Difficulty: Hard
 * Pattern: Sliding Window (atMost(K) - atMost(K - 1))
 * Approach: Nested HashSet as brute, or subtract atMost(K - 1) from atMost(K) as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class SubarraysWithKDifferentIntegers {

    // Brute: count distinct values for every subarray
    static int countBrute(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return 0;
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i; j < nums.length; j++) {
                seen.add(nums[j]);
                if (seen.size() == k) total++;
                else if (seen.size() > k) break;
            }
        }
        return total;
    }
}
