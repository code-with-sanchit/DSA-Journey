/**
 * Problem: Find the middle node of a singly linked list (second middle for even length)
 * Difficulty: Easy
 * Pattern: Tortoise and Hare (Slow & Fast Pointers)
 * Approach: Count length in pass 1 and walk to length/2 as brute, or use slow/fast pointers in one pass.
 * TC: O(N)
 * SC: O(1)
 */

class MiddleOfLinkedList {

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

    // Brute: two passes counting length first
    static Node middleBrute(Node head) {
        if (head == null) return null;
        int len = 0;
        for (Node c = head; c != null; c = c.next) len++;
        Node cur = head;
        for (int i = 0; i < len / 2; i++) cur = cur.next;
        return cur;
    }

    // Optimal: slow moves 1 step, fast moves 2 steps
    static Node middleOptimal(Node head) {
        if (head == null) return null;
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        System.out.println(middleBrute(fromArray(new int[]{1, 2, 3, 4, 5})).data);
        System.out.println(middleOptimal(fromArray(new int[]{1, 2, 3, 4, 5, 6})).data);
        System.out.println(middleOptimal(fromArray(new int[]{7})).data);
    }
}
