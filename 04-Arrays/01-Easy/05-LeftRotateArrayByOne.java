/**
 * Problem: Left rotate an array by one position
 * Difficulty: Easy
 * Pattern: In-Place Shifting
 * Approach: Copy into a temp array shifted left as brute, or save arr[0], shift left in place, and put at end.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Arrays;

class LeftRotateArrayByOne {

    // Brute: copy shifted positions into a new array
    static void rotateBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        int[] temp = new int[n];
        for (int i = 1; i < n; i++) {
            temp[i - 1] = arr[i];
        }
        temp[n - 1] = arr[0];
        System.arraycopy(temp, 0, arr, 0, n);
    }

    // Optimal: shift elements left in place using one temp variable
    static void rotateOptimal(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        rotateBrute(a);
        System.out.println(Arrays.toString(a));

        int[] b = {10, 20, 30};
        rotateOptimal(b);
        System.out.println(Arrays.toString(b));

        int[] c = {7};
        rotateOptimal(c);
        System.out.println(Arrays.toString(c));
    }
}
