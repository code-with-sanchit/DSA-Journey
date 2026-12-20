/**
 * Problem: Detect if a singly linked list contains a cycle
 * Difficulty: Easy
 * Pattern: Floyd's Cycle Detection
 * Approach: Track visited node references in a HashSet as brute, or advance slow/fast pointers as optimal.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.HashSet;
import java.util.Set;

class DetectLoop {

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

    // Brute: record visited nodes in a HashSet
    static boolean hasCycleBrute(Node head) {
        Set<Node> seen = new HashSet<>();
        for (Node cur = head; cur != null; cur = cur.next) {
            if (!seen.add(cur)) return true;
        }
        return false;
    }

    // Optimal: Floyd's slow and fast pointers meet inside any cycle
    static boolean hasCycleOptimal(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node a = fromArray(new int[]{1, 2, 3, 4});
        a.next.next.next.next = a.next;
        System.out.println(hasCycleBrute(a));
        System.out.println(hasCycleOptimal(a));
        System.out.println(hasCycleOptimal(fromArray(new int[]{1, 2, 3})));
    }
}
