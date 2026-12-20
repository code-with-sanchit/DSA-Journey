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

    // Optimal: verify each adjacent pair is non-decreasing
    static boolean isSortedOptimal(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isSortedBrute(new int[]{1, 2, 2, 4}));
        System.out.println(isSortedOptimal(new int[]{5, 4, 6, 7}));
        System.out.println(isSortedOptimal(new int[]{42}));
    }
}
