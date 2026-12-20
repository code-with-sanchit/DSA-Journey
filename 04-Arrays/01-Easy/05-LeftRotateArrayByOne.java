/**
 * Problem: Left rotate an array by one position
 * Difficulty: Easy
 * Pattern: In-Place Shifting
 * Approach: Copy into a temp array shifted left as brute, or save arr[0], shift left in place, and put at end.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Arrays;

class LeftRotateArrayByOne {

    // Brute: copy shifted positions into a new array
    static void rotateBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        int[] temp = new int[n];
        for (int i = 1; i < n; i++) {
            temp[i - 1] = arr[i];
        }
        temp[n - 1] = arr[0];
        System.arraycopy(temp, 0, arr, 0, n);
    }
}
