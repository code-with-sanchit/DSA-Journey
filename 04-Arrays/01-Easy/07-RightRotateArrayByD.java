/**
 * Problem: Right rotate an array by D positions
 * Difficulty: Easy
 * Pattern: Reversal Algorithm
 * Approach: Shift right D times as brute, store last D items as better, or reverse three segments in place.
 * TC: O(N * D) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(D) better
 */

import java.util.Arrays;

class RightRotateArrayByD {

    // Brute: repeat right-rotate-by-one d times
    static void rotateBrute(int[] arr, int d) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        d = ((d % n) + n) % n;
        for (int k = 0; k < d; k++) {
            int last = arr[n - 1];
            for (int i = n - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }
            arr[0] = last;
        }
    }

    // Better: save last d elements, shift prefix right, place saved elements at front
    static void rotateBetter(int[] arr, int d) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        d = ((d % n) + n) % n;
        int[] temp = new int[d];
        System.arraycopy(arr, n - d, temp, 0, d);
        for (int i = n - d - 1; i >= 0; i--) {
            arr[i + d] = arr[i];
        }
        System.arraycopy(temp, 0, arr, 0, d);
    }

    // Optimal: reverse [n-d..n-1], [0..n-d-1], then whole array
    static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            l++;
            r--;
        }
    }

    static void rotateOptimal(int[] arr, int d) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        d = ((d % n) + n) % n;
        reverse(arr, n - d, n - 1);
        reverse(arr, 0, n - d - 1);
        reverse(arr, 0, n - 1);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        rotateBrute(a, 2);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 2, 3, 4, 5, 6, 7};
        rotateBetter(b, 3);
        System.out.println(Arrays.toString(b));

        int[] c = {1, 2, 3, 4, 5, 6, 7};
        rotateOptimal(c, 10);
        System.out.println(Arrays.toString(c));
    }
}
