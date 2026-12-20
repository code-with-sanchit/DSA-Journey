/**
 * Problem: Group all odd-positioned nodes followed by even-positioned nodes (1-indexed)
 * Difficulty: Medium
 * Pattern: Two Chain Pointers
 * Approach: Collect values into a list as brute, or relink odd and even chains in place as optimal.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.ArrayList;
import java.util.List;

class SegregateOddEvenNodes {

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

    // Brute: copy odd-position values then even-position values back
    static Node oddEvenBrute(Node head) {
        if (head == null || head.next == null) return head;
        List<Integer> vals = new ArrayList<>();
        Node cur = head;
        while (cur != null) {
            vals.add(cur.data);
            cur = (cur.next != null) ? cur.next.next : null;
        }
        cur = head.next;
        while (cur != null) {
            vals.add(cur.data);
            cur = (cur.next != null) ? cur.next.next : null;
        }
        cur = head;
        for (int v : vals) {
            cur.data = v;
            cur = cur.next;
        }
        return head;
    }

    // Optimal: maintain odd and even pointers and link odd tail to even head
    static Node oddEvenOptimal(Node head) {
        if (head == null || head.next == null) return head;
        Node odd = head, even = head.next, evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(oddEvenBrute(fromArray(new int[]{1, 2, 3, 4, 5}))));
        System.out.println(toStr(oddEvenOptimal(fromArray(new int[]{2, 1, 3, 5, 6, 4, 7}))));
        System.out.println(toStr(oddEvenOptimal(fromArray(new int[]{10}))));
    }
}
