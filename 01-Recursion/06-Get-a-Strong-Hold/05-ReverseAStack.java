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

    // Optimal (recursion constraint): insert an element at bottom of stack
    static void insertAtBottom(Stack<Integer> st, int val) {
        if (st.isEmpty()) {
            st.push(val);
            return;
        }
        int top = st.pop();
        insertAtBottom(st, val);
        st.push(top);
    }

    static void reverseRecursive(Stack<Integer> st) {
        if (st == null || st.size() <= 1) {
            return;
        }
        int top = st.pop();
        reverseRecursive(st);
        insertAtBottom(st, top);
    }

    public static void main(String[] args) {
        Stack<Integer> s1 = new Stack<>();
        for (int x : new int[]{1, 2, 3, 4}) s1.push(x);
        reverseWithQueue(s1);
        System.out.println("queue reverse: " + s1);

        Stack<Integer> s2 = new Stack<>();
        for (int x : new int[]{10, 20, 30}) s2.push(x);
        reverseRecursive(s2);
        System.out.println("recursive reverse: " + s2);
    }
}
