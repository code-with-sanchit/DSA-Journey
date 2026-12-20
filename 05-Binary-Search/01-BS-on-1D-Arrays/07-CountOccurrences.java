/**
 * Problem: Count total occurrences of target in a sorted array
 * Difficulty: Easy
 * Pattern: Binary Search (Bounds)
 * Approach: Count linearly as brute, or subtract lowerBound from upperBound in O(log N).
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class CountOccurrences {

    // Brute: linear count
    static int countBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int cnt = 0;
        for (int num : arr) {
            if (num == target) cnt++;
        }
        return cnt;
    }

    // Optimal: upperBound(target) - lowerBound(target)
    static int bound(int[] arr, int target, boolean upper) {
        int low = 0, high = arr.length - 1, ans = arr.length;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (upper ? arr[mid] > target : arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static int countOptimal(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        return bound(arr, target, true) - bound(arr, target, false);
    }

    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 2, 2, 3};
        System.out.println(countBrute(a, 2));
        System.out.println(countOptimal(a, 2));
        System.out.println(countOptimal(a, 4));
    }
}
