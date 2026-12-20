/**
 * Problem: Find the index of any peak element (strictly greater than its neighbors)
 * Difficulty: Medium
 * Pattern: Binary Search on Slope
 * Approach: Check every index linearly as brute, or climb toward the higher neighbor with binary search.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class FindPeakElement {

    // Brute: scan checking left and right neighbors
    static int peakBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            boolean leftOk = (i == 0) || arr[i] > arr[i - 1];
            boolean rightOk = (i == n - 1) || arr[i] > arr[i + 1];
            if (leftOk && rightOk) {
                return i;
            }
        }
        return -1;
    }

    // Optimal: binary search moves toward the rising slope
    static int peakOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int n = arr.length;
        if (n == 1 || arr[0] > arr[1]) return 0;
        if (arr[n - 1] > arr[n - 2]) return n - 1;
        int low = 1, high = n - 2;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            if (arr[mid] > arr[mid - 1]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(peakBrute(new int[]{1, 2, 3, 1}));
        System.out.println(peakOptimal(new int[]{1, 2, 1, 3, 5, 6, 4}));
        System.out.println(peakOptimal(new int[]{10}));
    }
}
