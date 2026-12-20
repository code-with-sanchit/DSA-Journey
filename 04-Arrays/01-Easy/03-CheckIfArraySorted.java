/**
 * Problem: Check whether an array is sorted in non-decreasing order
 * Difficulty: Easy
 * Pattern: Linear Scan
 * Approach: Check every pair as brute, or just compare adjacent elements in a single pass.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1)
 */

class CheckIfArraySorted {

    // Brute: compare every element with every element after it
    static boolean isSortedBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[i]) {
                    return false;
                }
            }
        }
        return true;
    }
}
