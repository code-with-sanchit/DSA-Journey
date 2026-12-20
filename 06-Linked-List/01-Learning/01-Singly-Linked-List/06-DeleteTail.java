/**
 * Problem: Delete the tail node of a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Stop at the second-to-last node and set its next pointer to null.
 *           Only one linear scan approach exists without a tail/prev pointer.
 * TC: O(N)
 * SC: O(1)
 */

class DeleteTail {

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

    // Optimal: walk until cur.next.next is null and unlink tail
    static Node deleteTail(Node head) {
        if (head == null || head.next == null) return null;
        Node cur = head;
        while (cur.next.next != null) {
            cur = cur.next;
        }
        cur.next = null;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteTail(fromArray(new int[]{1, 2, 3, 4}))));
        System.out.println(toStr(deleteTail(fromArray(new int[]{7}))));
        System.out.println(toStr(deleteTail(null)));
    }
}
