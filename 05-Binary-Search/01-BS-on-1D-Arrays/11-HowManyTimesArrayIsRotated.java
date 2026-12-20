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

    // Optimal: binary search keeping minimum value and its index
    static int rotationsOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int low = 0, high = arr.length - 1;
        int minVal = arr[0], minIdx = 0;
        while (low <= high) {
            if (arr[low] <= arr[high]) {
                if (arr[low] < minVal) {
                    minVal = arr[low];
                    minIdx = low;
                }
                break;
            }
            int mid = low + (high - low) / 2;
            if (arr[low] <= arr[mid]) {
                if (arr[low] < minVal) {
                    minVal = arr[low];
                    minIdx = low;
                }
                low = mid + 1;
            } else {
                if (arr[mid] < minVal) {
                    minVal = arr[mid];
                    minIdx = mid;
                }
                high = mid - 1;
            }
        }
        return minIdx;
    }

    public static void main(String[] args) {
        System.out.println(rotationsBrute(new int[]{4, 5, 6, 7, 0, 1, 2, 3}));
        System.out.println(rotationsOptimal(new int[]{3, 4, 5, 1, 2}));
        System.out.println(rotationsOptimal(new int[]{1, 2, 3, 4}));
    }
}
