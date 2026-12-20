/**
 * Problem: Find first and last occurrence index of target in a sorted array
 * Difficulty: Medium
 * Pattern: Binary Search (Bounds)
 * Approach: Linear scan as brute, or two binary searches for leftmost and rightmost target index.
 *           Returns {-1, -1} if target is absent.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

import java.util.Arrays;

class FirstAndLastOccurrence {

    // Brute: scan once recording first and last match
    static int[] rangeBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int first = -1, last = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (first == -1) first = i;
                last = i;
            }
        }
        return new int[]{first, last};
    }

    // Optimal: binary search helper for first or last index
    static int findBound(int[] arr, int target, boolean findFirst) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                ans = mid;
                if (findFirst) high = mid - 1;
                else low = mid + 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    static int[] rangeOptimal(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int first = findBound(arr, target, true);
        if (first == -1) {
            return new int[]{-1, -1};
        }
        return new int[]{first, findBound(arr, target, false)};
    }

    public static void main(String[] args) {
        int[] a = {5, 7, 7, 8, 8, 10};
        System.out.println(Arrays.toString(rangeBrute(a, 8)));
        System.out.println(Arrays.toString(rangeOptimal(a, 6)));
        System.out.println(Arrays.toString(rangeOptimal(a, 7)));
    }
}
