/**
 * Problem: Find smallest index i in sorted array such that arr[i] >= x (else array length)
 * Difficulty: Easy
 * Pattern: Binary Search (Bound)
 * Approach: Scan from left as brute, or binary search shrinking high when arr[mid] >= x.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class LowerBound {

    // Brute: first index with value >= x
    static int lowerBoundBrute(int[] arr, int x) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= x) {
                return i;
            }
        }
        return arr.length;
    }

    // Optimal: binary search for earliest index >= x
    static int lowerBoundOptimal(int[] arr, int x) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int low = 0, high = arr.length - 1, ans = arr.length;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= x) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] a = {3, 5, 8, 15, 19};
        System.out.println(lowerBoundBrute(a, 9));
        System.out.println(lowerBoundOptimal(a, 8));
        System.out.println(lowerBoundOptimal(a, 25));
    }
}
