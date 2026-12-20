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
}
