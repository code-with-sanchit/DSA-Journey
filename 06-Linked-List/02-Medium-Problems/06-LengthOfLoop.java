/**
 * Problem: Find the number of nodes in a linked list cycle (0 if no cycle)
 * Difficulty: Easy
 * Pattern: Floyd's Cycle Detection
 * Approach: Map node to step index as brute, or detect meeting node with Floyd and count one full lap.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.HashMap;
import java.util.Map;

class LengthOfLoop {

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

    // Brute: store first visit step number for each node
    static int loopLengthBrute(Node head) {
        Map<Node, Integer> stepMap = new HashMap<>();
        int step = 0;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (stepMap.containsKey(cur)) {
                return step - stepMap.get(cur);
            }
            stepMap.put(cur, step++);
        }
        return 0;
    }

    // Optimal: walk around cycle once from meeting node
    static int loopLengthOptimal(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                int len = 1;
                fast = fast.next;
                while (fast != slow) {
                    fast = fast.next;
                    len++;
                }
                return len;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Node a = fromArray(new int[]{1, 2, 3, 4, 5});
        a.next.next.next.next.next = a.next.next;
        System.out.println(loopLengthBrute(a));
        System.out.println(loopLengthOptimal(a));
        System.out.println(loopLengthOptimal(fromArray(new int[]{1, 2, 3})));
    }
}
