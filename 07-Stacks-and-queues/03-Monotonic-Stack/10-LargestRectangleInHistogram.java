/**
 * Problem: Find the largest rectangular area in a histogram
 * Difficulty: Hard
 * Pattern: Monotonic Stack
 * Approach: Expand left/right per bar as brute, precompute PSE/NSE arrays as better, single-pass stack as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute, O(N) better/optimal
 */

import java.util.Stack;

class LargestRectangleInHistogram {

    // Brute: expand left and right while bar height >= h[i]
    static int largestBrute(int[] h) {
        if (h == null || h.length == 0) return 0;
        int best = 0;
        for (int i = 0; i < h.length; i++) {
            int l = i, r = i;
            while (l > 0 && h[l - 1] >= h[i]) l--;
            while (r < h.length - 1 && h[r + 1] >= h[i]) r++;
            best = Math.max(best, h[i] * (r - l + 1));
        }
        return best;
    }

    // Better: compute previous smaller and next smaller boundaries
    static int largestBetter(int[] h) {
        if (h == null || h.length == 0) return 0;
        int n = h.length;
        int[] left = new int[n], right = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) st.pop();
            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) st.pop();
            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, h[i] * (right[i] - left[i] - 1));
        }
        return best;
    }

    // Optimal: single pass popping taller bars and computing area immediately
    static int largestOptimal(int[] h) {
        if (h == null || h.length == 0) return 0;
        int n = h.length, best = 0;
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : h[i];
            while (!st.isEmpty() && h[st.peek()] >= cur) {
                int height = h[st.pop()];
                int width = st.isEmpty() ? i : (i - st.peek() - 1);
                best = Math.max(best, height * width);
            }
            st.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(largestBrute(new int[]{2, 1, 5, 6, 2, 3}));
        System.out.println(largestBetter(new int[]{2, 4}));
        System.out.println(largestOptimal(new int[]{6, 2, 5, 4, 5, 1, 6}));
    }
}
