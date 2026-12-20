/**
 * Problem: Delete the first node with value equal to X in a singly linked list
 * Difficulty: Easy
 * Pattern: Pointer Rewiring
 * Approach: Handle matching head, otherwise walk tracking previous node and unlink on match.
 *           Only one linear scan approach exists.
 * TC: O(N)
 * SC: O(1)
 */

class DeleteNodeWithValueX {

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

    // Optimal: walk until next node holds target value and unlink it
    static Node deleteValue(Node head, int x) {
        if (head == null) return null;
        if (head.data == x) return head.next;
        Node cur = head;
        while (cur.next != null) {
            if (cur.next.data == x) {
                cur.next = cur.next.next;
                break;
            }
            cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteValue(fromArray(new int[]{5, 10, 15}), 10)));
        System.out.println(toStr(deleteValue(fromArray(new int[]{5, 10}), 5)));
        System.out.println(toStr(deleteValue(fromArray(new int[]{5, 10}), 99)));
    }
}
