/**
 * Problem: Delete the Kth node (1-indexed) from a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Handle k == 1 separately, otherwise stop at node k - 1 and bypass node k.
 *           Only one linear traversal exists.
 * TC: O(K) worst case O(N)
 * SC: O(1)
 */

class DeleteKthNode {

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

    // Optimal: traverse to node k - 1 and relink past kth node
    static Node deleteKth(Node head, int k) {
        if (head == null || k <= 0) return head;
        if (k == 1) return head.next;
        Node cur = head;
        int pos = 1;
        while (cur.next != null && pos < k - 1) {
            cur = cur.next;
            pos++;
        }
        if (cur.next != null) {
            cur.next = cur.next.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteKth(fromArray(new int[]{1, 2, 3, 4}), 2)));
        System.out.println(toStr(deleteKth(fromArray(new int[]{1, 2, 3}), 1)));
        System.out.println(toStr(deleteKth(fromArray(new int[]{1, 2}), 5)));
    }
}
