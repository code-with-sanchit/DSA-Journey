/**
 * Problem: Delete the tail node of a doubly linked list
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Walk to tail, then unlink via tail.prev.next = null.
 * TC: O(N)
 * SC: O(1)
 */

class DeleteTailOfDLL {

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

    // Optimal: walk to tail and clear both links to it
    static DNode deleteTail(DNode head) {
        if (head == null || head.next == null) return null;
        DNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.prev.next = null;
        tail.prev = null;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteTail(fromArray(new int[]{1, 2, 3}))));
        System.out.println(toStr(deleteTail(fromArray(new int[]{7}))));
        System.out.println(toStr(deleteTail(null)));
    }
}
