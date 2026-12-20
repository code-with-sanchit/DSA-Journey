/**
 * Problem: Find the next greater element to the right for every index (or -1 if none)
 * Difficulty: Easy
 * Pattern: Monotonic Stack
 * Approach: Nested right scan as brute, or right-to-left decreasing monotonic stack as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Stack;

class NextGreaterElement {

    // Brute: scan right for each element
    static int[] ngeBrute(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int n = arr.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = -1;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[i]) {
                    res[i] = arr[j];
                    break;
                }
            }
        }
        return res;
    }
}
