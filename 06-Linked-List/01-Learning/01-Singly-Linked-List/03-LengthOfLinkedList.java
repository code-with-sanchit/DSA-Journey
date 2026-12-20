/**
 * Problem: Find the number of nodes in a singly linked list
 * Difficulty: Easy
 * Pattern: Linked List Traversal
 * Approach: Count recursively as brute, or iterate with a counter for O(1) extra space.
 * TC: O(N)
 * SC: O(N) recursive, O(1) iterative
 */

class LengthOfLinkedList {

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

    // Brute: recursive length count
    static int lengthRec(Node head) {
        if (head == null) return 0;
        return 1 + lengthRec(head.next);
    }
}
