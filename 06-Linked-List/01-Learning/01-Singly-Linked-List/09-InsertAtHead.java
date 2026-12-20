/**
 * Problem: Insert a new node at the head of a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Create a new node whose next points to current head and return it.
 * TC: O(1)
 * SC: O(1)
 */

class InsertAtHead {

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

    // Optimal: link new node directly before head
    static Node insertHead(Node head, int val) {
        return new Node(val, head);
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertHead(fromArray(new int[]{2, 3, 4}), 1)));
        System.out.println(toStr(insertHead(null, 99)));
        System.out.println(toStr(insertHead(fromArray(new int[]{5}), 0)));
    }
}
