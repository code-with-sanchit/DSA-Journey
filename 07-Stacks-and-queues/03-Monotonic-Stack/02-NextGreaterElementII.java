/**
 * Problem: Find the next greater element for each index in a circular array
 * Difficulty: Medium
 * Pattern: Monotonic Stack (Circular Doubling)
 * Approach: Check wrapped indices with inner loop as brute, or simulate double pass 2n-1..0 with monotonic stack.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Stack;

class NextGreaterElementII {

    // Brute: wrap around checking next n - 1 positions
    static int[] nge2Brute(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int n = arr.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = -1;
            for (int step = 1; step < n; step++) {
                int j = (i + step) % n;
                if (arr[j] > arr[i]) {
                    res[i] = arr[j];
                    break;
                }
            }
        }
        return res;
    }

    // Optimal: iterate virtual doubled array backwards with monotonic stack
    static int[] nge2Optimal(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 2 * n - 1; i >= 0; i--) {
            int val = arr[i % n];
            while (!st.isEmpty() && st.peek() <= val) st.pop();
            if (i < n) res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(val);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nge2Brute(new int[]{1, 2, 1})));
        System.out.println(Arrays.toString(nge2Optimal(new int[]{5, 4, 3, 2, 1})));
        System.out.println(Arrays.toString(nge2Optimal(new int[]{2, 10, 12, 1, 11})));
    }
}
