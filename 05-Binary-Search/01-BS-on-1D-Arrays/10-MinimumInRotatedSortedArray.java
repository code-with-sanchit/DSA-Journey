/**
 * Problem: Find the minimum element in a rotated sorted array with unique values
 * Difficulty: Medium
 * Pattern: Binary Search
 * Approach: Linear scan as brute, or pick minimum of sorted half and continue searching the unsorted half.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class MinimumInRotatedSortedArray {

    // Brute: linear scan for minimum value
    static int findMinBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int min = arr[0];
        for (int num : arr) {
            if (num < min) min = num;
        }
        return min;
    }

    // Optimal: discard sorted half after recording its leftmost element
    static int findMinOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int low = 0, high = arr.length - 1;
        int ans = arr[0];
        while (low <= high) {
            if (arr[low] <= arr[high]) {
                ans = Math.min(ans, arr[low]);
                break;
            }
            int mid = low + (high - low) / 2;
            if (arr[low] <= arr[mid]) {
                ans = Math.min(ans, arr[low]);
                low = mid + 1;
            } else {
                ans = Math.min(ans, arr[mid]);
                high = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(findMinBrute(new int[]{3, 4, 5, 1, 2}));
        System.out.println(findMinOptimal(new int[]{4, 5, 6, 7, 0, 1, 2}));
        System.out.println(findMinOptimal(new int[]{11, 13, 15, 17}));
    }
}
