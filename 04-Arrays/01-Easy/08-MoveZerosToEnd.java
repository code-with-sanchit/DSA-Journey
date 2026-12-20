/**
 * Problem: Move all zeros to the end of an array while keeping relative order of non-zero elements
 * Difficulty: Easy
 * Pattern: Two Pointers
 * Approach: Collect non-zero items in an extra array as brute, or swap non-zeros forward in place.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Arrays;

class MoveZerosToEnd {

    // Brute: copy non-zero values into a fresh array and fill trailing zeros
    static void moveBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int[] temp = new int[arr.length];
        int idx = 0;
        for (int num : arr) {
            if (num != 0) {
                temp[idx++] = num;
            }
        }
        System.arraycopy(temp, 0, arr, 0, arr.length);
    }
}
