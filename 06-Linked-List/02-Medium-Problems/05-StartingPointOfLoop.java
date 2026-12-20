/**
 * Problem: Return the node where a cycle begins (or null if acyclic)
 * Difficulty: Medium
 * Pattern: Floyd's Cycle Detection
 * Approach: Return first repeated node from HashSet as brute, or reset slow to head after meeting and step both by 1.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.HashSet;
import java.util.Set;

class StartingPointOfLoop {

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

    // Brute: first node already in visited set is cycle entry
    static Node startBrute(Node head) {
        Set<Node> seen = new HashSet<>();
        for (Node cur = head; cur != null; cur = cur.next) {
            if (!seen.add(cur)) return cur;
        }
        return null;
    }

    // Optimal: after slow and fast meet, move slow to head and step both by 1
    static Node startOptimal(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Node a = fromArray(new int[]{3, 2, 0, -4});
        a.next.next.next.next = a.next;
        System.out.println(startBrute(a).data);
        System.out.println(startOptimal(a).data);
        System.out.println(startOptimal(fromArray(new int[]{1, 2})));
    }
}
