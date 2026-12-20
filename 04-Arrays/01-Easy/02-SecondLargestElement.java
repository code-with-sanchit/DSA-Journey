/**
 * Problem: Find the second largest distinct element in an array
 * Difficulty: Easy
 * Pattern: Single Pass
 * Approach: Sort as brute, two-pass scan as better, or track largest and second largest together in one pass.
 * TC: O(N log N) brute, O(N) better/optimal
 * SC: O(N) brute copy, O(1) better/optimal
 */

import java.util.Arrays;

class SecondLargestElement {

    // Brute: sort a copy and scan backward for first value smaller than max
    static int secondLargestBrute(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        int largest = copy[copy.length - 1];
        for (int i = copy.length - 2; i >= 0; i--) {
            if (copy[i] < largest) {
                return copy[i];
            }
        }
        return -1;
    }

    // Better: find max in first pass and second largest in second pass
    static int secondLargestBetter(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int largest = arr[0];
        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }
        boolean found = false;
        int second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num < largest && (!found || num > second)) {
                second = num;
                found = true;
            }
        }
        return found ? second : -1;
    }
}
