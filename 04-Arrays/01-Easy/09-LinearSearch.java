/**
 * Problem: Find the index of a target element in an array using linear search
 * Difficulty: Easy
 * Pattern: Linear Scan
 * Approach: Check each index from left to right and return the first match or -1.
 *           Only linear scan works on an unsorted array without preprocessing.
 * TC: O(N)
 * SC: O(1)
 */

class LinearSearch {

    // Optimal: scan array sequentially and return index or -1
    static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 1, 9};
        System.out.println(search(arr, 7));
        System.out.println(search(arr, 5));
        System.out.println(search(new int[0], 1));
    }
}
