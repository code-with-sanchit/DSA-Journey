/**
 * Problem: Convert an integer array into a singly linked list
 * Difficulty: Easy
 * Pattern: Linked List Construction
 * Approach: Build recursively as brute, or link nodes iteratively with a tail mover pointer as optimal.
 * TC: O(N)
 * SC: O(N) recursion stack for brute, O(1) extra for optimal
 */

class ConvertArrayToLinkedList {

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

    // Brute (recursive): builds from front using call stack
    static Node buildRec(int[] arr, int idx) {
        if (arr == null || idx >= arr.length) return null;
        return new Node(arr[idx], buildRec(arr, idx + 1));
    }
}
