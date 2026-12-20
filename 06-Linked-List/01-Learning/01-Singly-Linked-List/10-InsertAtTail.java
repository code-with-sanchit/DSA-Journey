/**
 * Problem: Insert a new node at the tail of a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Handle empty list, otherwise walk to the last node and attach the new node.
 * TC: O(N)
 * SC: O(1)
 */

class InsertAtTail {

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

    // Optimal: walk to tail and append new node
    static Node insertTail(Node head, int val) {
        Node node = new Node(val);
        if (head == null) return node;
        Node cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = node;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertTail(fromArray(new int[]{1, 2, 3}), 4)));
        System.out.println(toStr(insertTail(null, 10)));
        System.out.println(toStr(insertTail(fromArray(new int[]{5}), 6)));
    }
}
