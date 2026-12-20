/**
 * Problem: Find the next greater element for each index in a circular array
 * Difficulty: Medium
 * Pattern: Monotonic Stack (Circular Doubling)
 * Approach: Check wrapped indices with inner loop as brute, or simulate double pass 2n-1..0 with monotonic stack.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Stack;

class NextGreaterElementII {

    // Brute: wrap around checking next n - 1 positions
    static int[] nge2Brute(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int n = arr.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = -1;
            for (int step = 1; step < n; step++) {
                int j = (i + step) % n;
                if (arr[j] > arr[i]) {
                    res[i] = arr[j];
                    break;
                }
            }
        }
        return res;
    }
}
