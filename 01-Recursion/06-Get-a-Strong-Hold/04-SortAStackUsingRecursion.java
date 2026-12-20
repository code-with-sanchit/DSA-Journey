/**
 * Problem: Sort a stack in ascending order (largest on top) using recursion
 * Difficulty: Medium
 * Pattern: Recursion on Stack
 * Approach: Sort using an extra list as brute, or recursively pop and insert each value in sorted position.
 * TC: O(N log N) brute, O(N^2) recursive
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class SortAStackUsingRecursion {

    // Brute: dump stack into a list, sort it, push back
    static void sortWithList(Stack<Integer> st) {
        if (st == null || st.size() <= 1) {
            return;
        }
        List<Integer> items = new ArrayList<>();
        while (!st.isEmpty()) {
            items.add(st.pop());
        }
        Collections.sort(items);
        for (int num : items) {
            st.push(num);
        }
    }

    // Optimal (recursion constraint): insert element into already sorted stack
    static void insertSorted(Stack<Integer> st, int val) {
        if (st.isEmpty() || st.peek() <= val) {
            st.push(val);
            return;
        }
        int top = st.pop();
        insertSorted(st, val);
        st.push(top);
    }

    static void sortRecursive(Stack<Integer> st) {
        if (st == null || st.size() <= 1) {
            return;
        }
        int top = st.pop();
        sortRecursive(st);
        insertSorted(st, top);
    }

    public static void main(String[] args) {
        Stack<Integer> s1 = new Stack<>();
        for (int x : new int[]{3, 1, 4, 2}) s1.push(x);
        sortWithList(s1);
        System.out.println("list sort: " + s1);

        Stack<Integer> s2 = new Stack<>();
        for (int x : new int[]{30, -5, 18, 14, -3}) s2.push(x);
        sortRecursive(s2);
        System.out.println("recursive sort: " + s2);
    }
}
