/**
 * Problem: Check whether a singly linked list is a palindrome
 * Difficulty: Easy
 * Pattern: Slow/Fast + Reverse Second Half
 * Approach: Copy values to a stack as brute, or reverse second half, compare, and restore original list.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Stack;

class PalindromeLinkedList {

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

    // Brute: push all values onto a stack and compare in second pass
    static boolean isPalBrute(Node head) {
        Stack<Integer> st = new Stack<>();
        for (Node c = head; c != null; c = c.next) st.push(c.data);
        for (Node c = head; c != null; c = c.next) {
            if (c.data != st.pop()) return false;
        }
        return true;
    }

    // Optimal: reverse second half in place, compare halves, restore list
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

    static boolean isPalOptimal(Node head) {
        if (head == null || head.next == null) return true;
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node revHead = reverse(slow.next);
        Node p1 = head, p2 = revHead;
        boolean ok = true;
        while (p2 != null) {
            if (p1.data != p2.data) {
                ok = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        slow.next = reverse(revHead);
        return ok;
    }

    public static void main(String[] args) {
        System.out.println(isPalBrute(fromArray(new int[]{1, 2, 2, 1})));
        System.out.println(isPalOptimal(fromArray(new int[]{1, 2, 3, 2, 1})));
        System.out.println(isPalOptimal(fromArray(new int[]{1, 2})));
    }
}
