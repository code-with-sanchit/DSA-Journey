/**
 * Problem: Delete the middle node of a singly linked list
 * Difficulty: Medium
 * Pattern: Slow and Fast Pointers
 * Approach: Count length in pass 1 as brute, or start fast two steps ahead so slow stops right before middle.
 * TC: O(N)
 * SC: O(1)
 */

class DeleteMiddleNode {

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

    // Brute: count total nodes then stop at mid - 1
    static Node deleteMidBrute(Node head) {
        if (head == null || head.next == null) return null;
        int len = 0;
        for (Node c = head; c != null; c = c.next) len++;
        Node cur = head;
        for (int i = 0; i < len / 2 - 1; i++) cur = cur.next;
        cur.next = cur.next.next;
        return head;
    }

    // Optimal: start fast at head.next.next so slow lands before middle
    static Node deleteMidOptimal(Node head) {
        if (head == null || head.next == null) return null;
        Node slow = head, fast = head.next.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteMidBrute(fromArray(new int[]{1, 3, 4, 7, 1, 2, 6}))));
        System.out.println(toStr(deleteMidOptimal(fromArray(new int[]{1, 2, 3, 4}))));
        System.out.println(toStr(deleteMidOptimal(fromArray(new int[]{1}))));
    }
}
