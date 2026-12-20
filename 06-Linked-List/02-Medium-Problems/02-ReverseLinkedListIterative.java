/**
 * Problem: Reverse a singly linked list iteratively
 * Difficulty: Easy
 * Pattern: Three-Pointer Reversal
 * Approach: Push values onto a stack as brute, or reverse next pointers in place using prev/cur/next.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Stack;

class ReverseLinkedListIterative {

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

    // Brute: rewrite node data using a stack
    static Node reverseBrute(Node head) {
        if (head == null || head.next == null) return head;
        Stack<Integer> st = new Stack<>();
        for (Node c = head; c != null; c = c.next) st.push(c.data);
        for (Node c = head; c != null; c = c.next) c.data = st.pop();
        return head;
    }
}
