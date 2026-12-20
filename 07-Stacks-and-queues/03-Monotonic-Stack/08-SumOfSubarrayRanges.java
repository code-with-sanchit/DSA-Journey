/**
 * Problem: Sum of (max - min) over every contiguous subarray
 * Difficulty: Medium
 * Pattern: Monotonic Stack Contribution
 * Approach: Nested running min/max as brute, or subtract sum of subarray minimums from sum of subarray maximums.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Stack;

class SumOfSubarrayRanges {

    // Brute: track min and max for every subarray [i..j]
    static long rangesBrute(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        long total = 0;
        for (int i = 0; i < arr.length; i++) {
            int mn = arr[i], mx = arr[i];
            for (int j = i; j < arr.length; j++) {
                mn = Math.min(mn, arr[j]);
                mx = Math.max(mx, arr[j]);
                total += (mx - mn);
            }
        }
        return total;
    }

    // Optimal: sum(subarray max) - sum(subarray min) via monotonic stacks
    static long sumContribution(int[] arr, boolean isMax) {
        int n = arr.length;
        int[] prev = new int[n], next = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && (isMax ? arr[st.peek()] < arr[i] : arr[st.peek()] > arr[i])) st.pop();
            prev[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && (isMax ? arr[st.peek()] <= arr[i] : arr[st.peek()] >= arr[i])) st.pop();
            next[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) arr[i] * (i - prev[i]) * (next[i] - i);
        }
        return sum;
    }

    static long rangesOptimal(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        return sumContribution(arr, true) - sumContribution(arr, false);
    }

    public static void main(String[] args) {
        System.out.println(rangesBrute(new int[]{1, 2, 3}));
        System.out.println(rangesOptimal(new int[]{1, 3, 3}));
        System.out.println(rangesOptimal(new int[]{4, -2, -3, 4, 1}));
    }
}
