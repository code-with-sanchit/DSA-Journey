/**
 * Problem: Delete the Kth node (1-indexed) of a doubly linked list
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Locate Kth node, then relink its prev and next neighbors together.
 * TC: O(K) worst case O(N)
 * SC: O(1)
 */

class DeleteKthNodeOfDLL {

    static class DNode {
        int data;
        DNode prev;
        DNode next;
        DNode(int data) { this.data = data; }
    }

    static DNode fromArray(int[] arr) {
        if (arr == null || arr.length == 0) return null;
        DNode head = new DNode(arr[0]);
        DNode cur = head;
        for (int i = 1; i < arr.length; i++) {
            DNode node = new DNode(arr[i]);
            cur.next = node;
            node.prev = cur;
            cur = node;
        }
        return head;
    }

    static String toStr(DNode head) {
        StringBuilder sb = new StringBuilder();
        DNode cur = head;
        while (cur != null) {
            sb.append(cur.data).append(" <-> ");
            cur = cur.next;
        }
        return sb.append("null").toString();
    }

    // Optimal: find kth node and bypass it cleanly
    static DNode deleteKth(DNode head, int k) {
        if (head == null || k <= 0) return head;
        DNode cur = head;
        int pos = 1;
        while (cur != null && pos < k) {
            cur = cur.next;
            pos++;
        }
        if (cur == null) return head;
        DNode back = cur.prev;
        DNode front = cur.next;
        if (back == null && front == null) return null;
        if (back == null) {
            front.prev = null;
            return front;
        }
        if (front == null) {
            back.next = null;
            return head;
        }
        back.next = front;
        front.prev = back;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteKth(fromArray(new int[]{1, 2, 3, 4}), 2)));
        System.out.println(toStr(deleteKth(fromArray(new int[]{1, 2, 3}), 1)));
        System.out.println(toStr(deleteKth(fromArray(new int[]{1, 2, 3}), 3)));
    }
}
