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
}
