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

    // Optimal: separate binary searches for floor and ceil
    static int[] floorCeilOptimal(int[] arr, int x) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int floor = -1, low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= x) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        int ceil = -1;
        low = 0;
        high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= x) {
                ceil = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[]{floor, ceil};
    }

    public static void main(String[] args) {
        int[] a = {3, 4, 4, 7, 8, 10};
        System.out.println(Arrays.toString(floorCeilBrute(a, 5)));
        System.out.println(Arrays.toString(floorCeilOptimal(a, 8)));
        System.out.println(Arrays.toString(floorCeilOptimal(a, 1)));
    }
}
