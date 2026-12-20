/**
 * Problem: Find the largest element in an array
 * Difficulty: Easy
 * Pattern: Single Pass
 * Approach: Sort the array as brute, or track the running max in one pass.
 * TC: O(N log N) brute, O(N) optimal
 * SC: O(N) brute copy, O(1) optimal
 */

import java.util.Arrays;

class LargestElement {

    // Brute: sort a copy and return the last element
    static int largestBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy[copy.length - 1];
    }
}
