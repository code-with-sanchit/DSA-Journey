/**
 * Problem: Delete the head node of a doubly linked list
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Move head to head.next and clear new head's prev pointer.
 * TC: O(1)
 * SC: O(1)
 */

class DeleteHeadOfDLL {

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

    // Optimal: detach head and null out new head's prev
    static DNode deleteHead(DNode head) {
        if (head == null || head.next == null) return null;
        DNode next = head.next;
        next.prev = null;
        head.next = null;
        return next;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteHead(fromArray(new int[]{1, 2, 3}))));
        System.out.println(toStr(deleteHead(fromArray(new int[]{5}))));
        System.out.println(toStr(deleteHead(null)));
    }
}
