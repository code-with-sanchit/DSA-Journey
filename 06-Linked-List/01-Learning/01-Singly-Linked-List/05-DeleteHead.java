/**
 * Problem: Delete the head node of a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Return head.next directly (or null if empty). Only one O(1) way exists.
 * TC: O(1)
 * SC: O(1)
 */

class DeleteHead {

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

    // Optimal: advance head reference by one node
    static Node deleteHead(Node head) {
        return (head == null) ? null : head.next;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteHead(fromArray(new int[]{1, 2, 3}))));
        System.out.println(toStr(deleteHead(fromArray(new int[]{9}))));
        System.out.println(toStr(deleteHead(null)));
    }
}
