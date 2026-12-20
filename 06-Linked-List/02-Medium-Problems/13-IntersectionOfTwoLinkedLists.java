/**
 * Problem: Find the intersection node of two singly linked lists (or null if disjoint)
 * Difficulty: Easy
 * Pattern: Two-Pointer Switching
 * Approach: HashSet of list A nodes as brute, length-difference alignment as better, switching heads as optimal.
 * TC: O(M + N)
 * SC: O(M) brute, O(1) better/optimal
 */

import java.util.HashSet;
import java.util.Set;

class IntersectionOfTwoLinkedLists {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
        Node(int data, Node next) { this.data = data; this.next = next; }
    }

    static Node fromArray(int[] arr) {
        if (arr == null || arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node cur = head;
        for (int i = 1; i < arr.length; i++) {
            cur.next = new Node(arr[i]);
            cur = cur.next;
        }
        return head;
    }

    static String toStr(Node head) {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.data).append(" -> ");
            cur = cur.next;
        }
        return sb.append("null").toString();
    }

    // Brute: store all nodes of list A in a HashSet
    static Node intersectBrute(Node a, Node b) {
        Set<Node> seen = new HashSet<>();
        for (Node c = a; c != null; c = c.next) seen.add(c);
        for (Node c = b; c != null; c = c.next) {
            if (seen.contains(c)) return c;
        }
        return null;
    }
}
