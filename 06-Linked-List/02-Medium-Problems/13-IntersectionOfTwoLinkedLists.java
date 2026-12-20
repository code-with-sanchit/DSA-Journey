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

    // Better: align longer list head by length difference
    static int length(Node h) {
        int len = 0;
        for (Node c = h; c != null; c = c.next) len++;
        return len;
    }

    static Node intersectBetter(Node a, Node b) {
        int l1 = length(a), l2 = length(b);
        while (l1 > l2) { a = a.next; l1--; }
        while (l2 > l1) { b = b.next; l2--; }
        while (a != null && b != null) {
            if (a == b) return a;
            a = a.next;
            b = b.next;
        }
        return null;
    }

    // Optimal: redirect each pointer to the other head upon hitting null
    static Node intersectOptimal(Node a, Node b) {
        if (a == null || b == null) return null;
        Node p1 = a, p2 = b;
        while (p1 != p2) {
            p1 = (p1 == null) ? b : p1.next;
            p2 = (p2 == null) ? a : p2.next;
        }
        return p1;
    }

    public static void main(String[] args) {
        Node common = fromArray(new int[]{8, 4, 5});
        Node a = new Node(4, new Node(1, common));
        Node b = new Node(5, new Node(6, new Node(1, common)));
        System.out.println(intersectBrute(a, b).data);
        System.out.println(intersectBetter(a, b).data);
        System.out.println(intersectOptimal(a, b).data);
    }
}
