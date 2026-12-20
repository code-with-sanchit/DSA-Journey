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

    // Optimal: atMost(k) - atMost(k - 1)
    static int atMost(int[] nums, int k) {
        if (k <= 0) return 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);
            while (freq.size() > k) {
                int lv = nums[left++];
                int cnt = freq.get(lv) - 1;
                if (cnt == 0) freq.remove(lv);
                else freq.put(lv, cnt);
            }
            total += (right - left + 1);
        }
        return total;
    }

    static int countOptimal(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return 0;
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public static void main(String[] args) {
        System.out.println(countBrute(new int[]{1, 2, 1, 2, 3}, 2));
        System.out.println(countOptimal(new int[]{1, 2, 1, 3, 4}, 3));
    }
}
