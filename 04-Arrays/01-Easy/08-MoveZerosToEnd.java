/**
 * Problem: Move all zeros to the end of an array while keeping relative order of non-zero elements
 * Difficulty: Easy
 * Pattern: Two Pointers
 * Approach: Collect non-zero items in an extra array as brute, or swap non-zeros forward in place.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Arrays;

class MoveZerosToEnd {

    // Brute: copy non-zero values into a fresh array and fill trailing zeros
    static void moveBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int[] temp = new int[arr.length];
        int idx = 0;
        for (int num : arr) {
            if (num != 0) {
                temp[idx++] = num;
            }
        }
        System.arraycopy(temp, 0, arr, 0, arr.length);
    }

    // Optimal: two pointers swap each non-zero element into position j
    static void moveOptimal(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                if (i != j) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
                j++;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        moveBrute(a);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 0, 2, 3, 0, 4, 0, 1};
        moveOptimal(b);
        System.out.println(Arrays.toString(b));

        int[] c = {0, 0, 0};
        moveOptimal(c);
        System.out.println(Arrays.toString(c));
    }
}
