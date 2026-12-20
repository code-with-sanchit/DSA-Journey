/**
 * Problem: Add 1 to a non-negative integer represented by a singly linked list (most significant digit first)
 * Difficulty: Medium
 * Pattern: List Reversal / Backtracking Carry
 * Approach: Reverse, add 1 with carry, and reverse back as brute, or propagate carry via recursion as optimal.
 * TC: O(N)
 * SC: O(1) iterative, O(N) recursive
 */

class AddOneToLinkedList {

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

    // Brute (iterative O(1) space): reverse list, add 1, reverse back
    static Node reverse(Node head) {
        Node prev = null, cur = head;
        while (cur != null) {
            Node front = cur.next;
            cur.next = prev;
            prev = cur;
            cur = front;
        }
        return prev;
    }

    static Node addOneIterative(Node head) {
        if (head == null) return new Node(1);
        head = reverse(head);
        Node cur = head;
        int carry = 1;
        while (cur != null && carry > 0) {
            int sum = cur.data + carry;
            cur.data = sum % 10;
            carry = sum / 10;
            if (cur.next == null && carry > 0) {
                cur.next = new Node(carry);
                carry = 0;
            }
            cur = cur.next;
        }
        return reverse(head);
    }

    // Optimal (single traversal via recursion): add carry on unwind without reversing
    static int addCarry(Node node) {
        if (node == null) return 1;
        int carry = addCarry(node.next);
        int sum = node.data + carry;
        node.data = sum % 10;
        return sum / 10;
    }

    static Node addOneRecursive(Node head) {
        int carry = addCarry(head);
        if (carry > 0) {
            return new Node(carry, head);
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(addOneIterative(fromArray(new int[]{1, 5, 9}))));
        System.out.println(toStr(addOneRecursive(fromArray(new int[]{9, 9, 9}))));
        System.out.println(toStr(addOneRecursive(fromArray(new int[]{0}))));
    }
}
