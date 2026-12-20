/**
 * Problem: Find two indices whose values sum to target (or return {-1, -1})
 * Difficulty: Easy
 * Pattern: HashMap / Two Pointers
 * Approach: Check all pairs as brute, sort + two pointers (on values/index pairs) as better, HashMap lookup as optimal.
 * TC: O(N^2) brute, O(N log N) better, O(N) optimal
 * SC: O(1) brute, O(N) better/optimal
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

class TwoSum {

    // Brute: try every pair of indices
    static int[] twoSumBrute(int[] arr, int target) {
        if (arr == null || arr.length < 2) {
            return new int[]{-1, -1};
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
