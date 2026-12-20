/**
 * Problem: Insert a new value immediately before the first node containing value X
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Check head first, otherwise stop when cur.next.data equals X and splice new node in.
 * TC: O(N)
 * SC: O(1)
 */

class InsertBeforeValueX {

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

    // Optimal: single pass stopping one node before target value
    static Node insertBefore(Node head, int val, int target) {
        if (head == null) return null;
        if (head.data == target) return new Node(val, head);
        Node cur = head;
        while (cur.next != null) {
            if (cur.next.data == target) {
                cur.next = new Node(val, cur.next);
                break;
            }
            cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertBefore(fromArray(new int[]{1, 2, 4}), 3, 4)));
        System.out.println(toStr(insertBefore(fromArray(new int[]{5, 10}), 1, 5)));
        System.out.println(toStr(insertBefore(fromArray(new int[]{5, 10}), 9, 99)));
    }
}
