/**
 * Problem: Reverse a stack using recursion
 * Difficulty: Medium
 * Pattern: Recursion on Stack
 * Approach: Copy elements through an auxiliary queue as brute, or recursively pop and insert each item at the bottom.
 * TC: O(N) brute, O(N^2) recursive
 * SC: O(N)
 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class ReverseAStack {

    // Brute: pop into a queue and push back to reverse order
    static void reverseWithQueue(Stack<Integer> st) {
        if (st == null || st.size() <= 1) {
            return;
        }
        Queue<Integer> q = new LinkedList<>();
        while (!st.isEmpty()) {
            q.add(st.pop());
        }
        while (!q.isEmpty()) {
            st.push(q.poll());
        }
    }
}
