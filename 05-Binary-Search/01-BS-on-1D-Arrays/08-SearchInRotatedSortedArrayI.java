/**
 * Problem: Search target in a rotated sorted array with distinct elements
 * Difficulty: Medium
 * Pattern: Binary Search (Half Identification)
 * Approach: Linear scan as brute, or determine which half is sorted at mid and discard the other half.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class SearchInRotatedSortedArrayI {

    // Brute: linear scan
    static int searchBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // Optimal: one side of mid is always sorted
    static int searchOptimal(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(searchBrute(a, 0));
        System.out.println(searchOptimal(a, 3));
        System.out.println(searchOptimal(a, 6));
    }
}
