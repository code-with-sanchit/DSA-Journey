/**
 * Problem: Reverse a singly linked list using recursion
 * Difficulty: Easy
 * Pattern: Linked List Recursion
 * Approach: Recursively reverse the tail starting at head.next, then point head.next.next back to head.
 * TC: O(N)
 * SC: O(N) recursion stack
 */

class ReverseLinkedListRecursive {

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

    // Optimal (recursive): reverse tail then flip link on unwind
    static Node reverseRecursive(Node head) {
        if (head == null || head.next == null) return head;
        Node newHead = reverseRecursive(head.next);
        Node front = head.next;
        front.next = head;
        head.next = null;
        return newHead;
    }

    public static void main(String[] args) {
        System.out.println(toStr(reverseRecursive(fromArray(new int[]{1, 2, 3, 4, 5}))));
        System.out.println(toStr(reverseRecursive(fromArray(new int[]{42}))));
        System.out.println(toStr(reverseRecursive(null)));
    }
}
