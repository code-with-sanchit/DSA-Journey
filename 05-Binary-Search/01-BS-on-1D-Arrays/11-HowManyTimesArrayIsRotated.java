/**
 * Problem: Find how many times a sorted distinct array has been right-rotated (index of minimum element)
 * Difficulty: Easy
 * Pattern: Binary Search
 * Approach: Linear scan for minimum index as brute, or binary search tracking minimum value and its index.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class HowManyTimesArrayIsRotated {

    // Brute: find index of the smallest element linearly
    static int rotationsBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int minIdx = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIdx]) {
                minIdx = i;
            }
        }
        return minIdx;
    }
}
