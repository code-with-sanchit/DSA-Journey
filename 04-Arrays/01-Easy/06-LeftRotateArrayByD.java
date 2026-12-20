/**
 * Problem: Left rotate an array by D positions
 * Difficulty: Easy
 * Pattern: Reversal Algorithm
 * Approach: Rotate by one D times as brute, copy prefix into temp as better, or reverse three segments in place.
 * TC: O(N * D) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(D) better
 */

import java.util.Arrays;

class LeftRotateArrayByD {

    // Brute: repeat left-rotate-by-one d times
    static void rotateBrute(int[] arr, int d) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        d = ((d % n) + n) % n;
        for (int k = 0; k < d; k++) {
            int first = arr[0];
            for (int i = 0; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[n - 1] = first;
        }
    }
}
