/**
 * Problem: Remove the Nth node from the end of a singly linked list
 * Difficulty: Medium
 * Pattern: Fast and Slow Pointers (Gap)
 * Approach: Count total length in pass 1 as brute, or advance fast pointer N steps ahead for a single pass.
 * TC: O(N)
 * SC: O(1)
 */

class RemoveNthNodeFromBack {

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

    // Brute: compute length first, then delete (len - n + 1)th node
    static Node removeBrute(Node head, int n) {
        if (head == null || n <= 0) return head;
        int len = 0;
        for (Node c = head; c != null; c = c.next) len++;
        if (n > len) return head;
        if (n == len) return head.next;
        Node cur = head;
        for (int i = 1; i < len - n; i++) cur = cur.next;
        cur.next = cur.next.next;
        return head;
    }

    // Optimal: maintain gap of n nodes between fast and slow pointers
    static Node removeOptimal(Node head, int n) {
        if (head == null || n <= 0) return head;
        Node fast = head;
        for (int i = 0; i < n; i++) {
            if (fast == null) return head;
            fast = fast.next;
        }
        if (fast == null) return head.next;
        Node slow = head;
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(removeBrute(fromArray(new int[]{1, 2, 3, 4, 5}), 2)));
        System.out.println(toStr(removeOptimal(fromArray(new int[]{1, 2}), 2)));
        System.out.println(toStr(removeOptimal(fromArray(new int[]{1}), 1)));
    }
}
