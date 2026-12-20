/**
 * Problem: Find floor (largest <= x) and ceil (smallest >= x) in a sorted array
 * Difficulty: Easy
 * Pattern: Binary Search
 * Approach: Linear scan as brute, or two binary searches updating candidate floor and ceil.
 *           Returns {floor, ceil} with -1 if either does not exist.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

import java.util.Arrays;

class FloorAndCeilInSortedArray {

    // Brute: scan whole array updating floor and ceil
    static int[] floorCeilBrute(int[] arr, int x) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int floor = -1, ceil = -1;
        for (int num : arr) {
            if (num <= x) {
                floor = num;
            }
            if (num >= x && ceil == -1) {
                ceil = num;
            }
        }
        return new int[]{floor, ceil};
    }
}
