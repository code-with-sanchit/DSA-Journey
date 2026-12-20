/**
 * Problem: Insert a node at the Kth position (1-indexed) in a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Handle k == 1 at head, otherwise stop at node k - 1 and splice the new node in.
 * TC: O(K) worst case O(N)
 * SC: O(1)
 */

class InsertAtKthPosition {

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

    // Optimal: walk to position k - 1 and insert new node
    static Node insertAtK(Node head, int val, int k) {
        if (k <= 0) return head;
        if (head == null) return (k == 1) ? new Node(val) : null;
        if (k == 1) return new Node(val, head);
        Node cur = head;
        int pos = 1;
        while (cur != null && pos < k - 1) {
            cur = cur.next;
            pos++;
        }
        if (cur != null) {
            cur.next = new Node(val, cur.next);
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertAtK(fromArray(new int[]{1, 2, 4}), 3, 3)));
        System.out.println(toStr(insertAtK(fromArray(new int[]{2, 3}), 1, 1)));
        System.out.println(toStr(insertAtK(fromArray(new int[]{1}), 9, 5)));
    }
}
