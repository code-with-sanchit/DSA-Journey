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

    // Optimal: maintain both largest and second largest in one scan
    static int secondLargestOptimal(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int largest = arr[0];
        boolean hasSecond = false;
        int second = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            int num = arr[i];
            if (num > largest) {
                second = largest;
                largest = num;
                hasSecond = true;
            } else if (num < largest && (!hasSecond || num > second)) {
                second = num;
                hasSecond = true;
            }
        }
        return hasSecond ? second : -1;
    }

    public static void main(String[] args) {
        System.out.println(secondLargestBrute(new int[]{1, 2, 4, 7, 7, 5}));
        System.out.println(secondLargestBetter(new int[]{10, 10, 10}));
        System.out.println(secondLargestOptimal(new int[]{12, 35, 1, 10, 34, 1}));
    }
}
