/**
 * Problem: Merge K sorted linked lists into a single sorted linked list
 * Difficulty: Hard
 * Pattern: Min-Heap K-Way Merge
 * Approach: Extract all values and sort as brute, or use a min-heap holding current head of each list.
 * TC: O(N log N) brute, O(N log K) optimal
 * SC: O(N) brute, O(K) optimal
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class MergeKSortedLists {

    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
        Node(int val, Node next) { this.val = val; this.next = next; }
    }

    static String toStr(Node h) {
        StringBuilder sb = new StringBuilder();
        for (Node c = h; c != null; c = c.next) sb.append(c.val).append(" -> ");
        return sb.append("null").toString();
    }

    // Brute: collect all values into a list, sort, build new chain
    static Node mergeBrute(Node[] lists) {
        List<Integer> vals = new ArrayList<>();
        if (lists != null) {
            for (Node h : lists) {
                for (Node c = h; c != null; c = c.next) vals.add(c.val);
            }
        }
        Collections.sort(vals);
        Node dummy = new Node(0), tail = dummy;
        for (int v : vals) { tail.next = new Node(v); tail = tail.next; }
        return dummy.next;
    }
}
