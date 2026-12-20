/**
 * Problem: Rotate a singly linked list right by K places
 * Difficulty: Medium
 * Pattern: Circular Link + Cut
 * Approach: Rotate right by 1 node K times as brute, or connect tail to head and break at len - (k % len).
 * TC: O(N * K) brute, O(N) optimal
 * SC: O(1)
 */

class RotateLinkedList {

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

    // Brute: move tail to head one step at a time
    static Node rotateBrute(Node head, int k) {
        if (head == null || head.next == null || k <= 0) return head;
        for (int i = 0; i < k; i++) {
            Node cur = head;
            while (cur.next.next != null) cur = cur.next;
            Node tail = cur.next;
            cur.next = null;
            tail.next = head;
            head = tail;
        }
        return head;
    }
}
