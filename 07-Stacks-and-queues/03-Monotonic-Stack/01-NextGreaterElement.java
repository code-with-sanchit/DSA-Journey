/**
 * Problem: Find the next greater element to the right for every index (or -1 if none)
 * Difficulty: Easy
 * Pattern: Monotonic Stack
 * Approach: Nested right scan as brute, or right-to-left decreasing monotonic stack as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Stack;

class NextGreaterElement {

    // Brute: scan right for each element
    static int[] ngeBrute(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int n = arr.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = -1;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[i]) {
                    res[i] = arr[j];
                    break;
                }
            }
        }
        return res;
    }

    // Optimal: monotonic decreasing stack walking right to left
    static int[] ngeOptimal(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= arr[i]) st.pop();
            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(ngeBrute(new int[]{4, 1, 2, 5})));
        System.out.println(Arrays.toString(ngeOptimal(new int[]{6, 0, 8, 1, 3})));
        System.out.println(Arrays.toString(ngeOptimal(new int[]{5, 4, 3})));
    }
}
