/**
 * Problem: Flatten a multi-level linked list where each next node heads a sorted child list
 * Difficulty: Hard
 * Pattern: Recursive Merge of Sorted Lists
 * Approach: Collect all values into an array and sort as brute, or recursively merge child lists right-to-left.
 * TC: O(N log N) brute, O(N * M) optimal merge
 * SC: O(N) brute, O(M) recursion stack optimal
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class FlatteningLinkedList {

    static class FNode {
        int data;
        FNode next;
        FNode child;
        FNode(int data) { this.data = data; }
    }

    static String childStr(FNode head) {
        StringBuilder sb = new StringBuilder();
        for (FNode c = head; c != null; c = c.child) sb.append(c.data).append(" -> ");
        return sb.append("null").toString();
    }

    // Brute: gather all values, sort, build fresh child list
    static FNode flattenBrute(FNode head) {
        List<Integer> vals = new ArrayList<>();
        for (FNode h = head; h != null; h = h.next) {
            for (FNode c = h; c != null; c = c.child) vals.add(c.data);
        }
        Collections.sort(vals);
        FNode dummy = new FNode(0), tail = dummy;
        for (int v : vals) {
            tail.child = new FNode(v);
            tail = tail.child;
        }
        return dummy.child;
    }

    // Optimal: merge sorted child lists recursively from right to left
    static FNode mergeChild(FNode a, FNode b) {
        FNode dummy = new FNode(0), tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) {
                tail.child = a;
                a = a.child;
            } else {
                tail.child = b;
                b = b.child;
            }
            tail = tail.child;
            tail.next = null;
        }
        tail.child = (a != null) ? a : b;
        return dummy.child;
    }

    static FNode flattenOptimal(FNode head) {
        if (head == null || head.next == null) return head;
        FNode mergedRight = flattenOptimal(head.next);
        head.next = null;
        return mergeChild(head, mergedRight);
    }

    public static void main(String[] args) {
        FNode n1 = new FNode(3);
        FNode n2 = new FNode(2); n2.child = new FNode(10);
        FNode n3 = new FNode(1); n3.child = new FNode(7); n3.child.child = new FNode(11);
        n1.next = n2; n2.next = n3;
        System.out.println(childStr(flattenBrute(n1)));
        System.out.println(childStr(flattenOptimal(n1)));
        System.out.println(childStr(flattenOptimal(null)));
    }
}
