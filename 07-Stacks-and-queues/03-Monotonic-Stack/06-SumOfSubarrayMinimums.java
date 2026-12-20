/**
 * Problem: Sum of the minimum element across every contiguous subarray modulo 1e9 + 7
 * Difficulty: Medium
 * Pattern: Monotonic Stack Contribution
 * Approach: Check every subarray min as brute, or count subarrays where each element is min using PSE/NSE stacks.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Stack;

class SumOfSubarrayMinimums {

    static final int MOD = 1_000_000_007;

    // Brute: track running minimum for each subarray [i..j]
    static int sumMinsBrute(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        long total = 0;
        for (int i = 0; i < arr.length; i++) {
            int mn = arr[i];
            for (int j = i; j < arr.length; j++) {
                mn = Math.min(mn, arr[j]);
                total = (total + mn) % MOD;
            }
        }
        return (int) total;
    }

    // Optimal: element contribution = arr[i] * (i - pse[i]) * (nse[i] - i)
    static int sumMinsOptimal(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int n = arr.length;
        int[] pse = new int[n], nse = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            long contrib = (long) (i - pse[i]) * (nse[i] - i) % MOD;
            contrib = contrib * arr[i] % MOD;
            total = (total + contrib) % MOD;
        }
        return (int) total;
    }

    public static void main(String[] args) {
        System.out.println(sumMinsBrute(new int[]{3, 1, 2, 4}));
        System.out.println(sumMinsOptimal(new int[]{11, 81, 94, 43, 3}));
        System.out.println(sumMinsOptimal(new int[]{2, 2, 2}));
    }
}
