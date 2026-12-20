/**
 * Problem: Introduce singly linked list node structure, construction, and traversal
 * Difficulty: Easy
 * Pattern: Linked List Basics
 * Approach: Create nodes linked via next pointers and traverse with a temporary pointer.
 *           Only one direct pointer-based representation exists.
 * TC: O(N)
 * SC: O(N) to store N nodes
 */

class IntroductionToLinkedList {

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

    // Basic traversal printing node values sequentially
    static void printList(Node head) {
        System.out.println(toStr(head));
    }

    public static void main(String[] args) {
        printList(fromArray(new int[]{2, 4, 6, 8}));
        printList(fromArray(new int[]{10}));
        printList(fromArray(new int[0]));
    }
}
