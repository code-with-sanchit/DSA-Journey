/**
 * Problem: Sort a singly linked list in ascending order
 * Difficulty: Medium
 * Pattern: Merge Sort on Linked List
 * Approach: Copy values into an ArrayList and sort as brute, or merge sort directly by splitting at middle.
 * TC: O(N log N)
 * SC: O(N) brute, O(log N) optimal recursion stack
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SortLinkedList {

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

    // Brute: extract values, sort list, rewrite node data
    static Node sortBrute(Node head) {
        if (head == null || head.next == null) return head;
        List<Integer> vals = new ArrayList<>();
        for (Node c = head; c != null; c = c.next) vals.add(c.data);
        Collections.sort(vals);
        Node cur = head;
        for (int v : vals) {
            cur.data = v;
            cur = cur.next;
        }
        return head;
    }
}
