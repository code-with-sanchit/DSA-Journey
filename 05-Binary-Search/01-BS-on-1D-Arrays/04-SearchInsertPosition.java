/**
 * Problem: Return index of target in sorted distinct array or index where it should be inserted
 * Difficulty: Easy
 * Pattern: Binary Search (Lower Bound)
 * Approach: Scan until arr[i] >= target as brute, or use lower bound binary search.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class SearchInsertPosition {

    // Brute: linear scan for first slot >= target
    static int searchInsertBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= target) {
                return i;
            }
        }
        return arr.length;
    }

    // Optimal: lower bound binary search
    static int searchInsertOptimal(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int low = 0, high = arr.length - 1, ans = arr.length;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 6};
        System.out.println(searchInsertBrute(a, 5));
        System.out.println(searchInsertOptimal(a, 2));
        System.out.println(searchInsertOptimal(a, 7));
    }
}
