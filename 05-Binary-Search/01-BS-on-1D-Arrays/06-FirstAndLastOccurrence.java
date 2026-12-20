/**
 * Problem: Find first and last occurrence index of target in a sorted array
 * Difficulty: Medium
 * Pattern: Binary Search (Bounds)
 * Approach: Linear scan as brute, or two binary searches for leftmost and rightmost target index.
 *           Returns {-1, -1} if target is absent.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

import java.util.Arrays;

class FirstAndLastOccurrence {

    // Brute: scan once recording first and last match
    static int[] rangeBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int first = -1, last = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (first == -1) first = i;
                last = i;
            }
        }
        return new int[]{first, last};
    }
}
