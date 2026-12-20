/**
 * Problem: Insert a new node before the Kth node (1-indexed) of a doubly linked list
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Walk to Kth node and splice the new node between kth.prev and kth.
 * TC: O(K) worst case O(N)
 * SC: O(1)
 */

class InsertBeforeKthNodeOfDLL {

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

    // Optimal: insert immediately before node at index k
    static DNode insertBeforeKth(DNode head, int val, int k) {
        if (k <= 0) return head;
        DNode node = new DNode(val);
        if (head == null) return (k == 1) ? node : null;
        if (k == 1) {
            node.next = head;
            head.prev = node;
            return node;
        }
        DNode cur = head;
        int pos = 1;
        while (cur != null && pos < k) {
            cur = cur.next;
            pos++;
        }
        if (cur == null) return head;
        DNode back = cur.prev;
        back.next = node;
        node.prev = back;
        node.next = cur;
        cur.prev = node;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertBeforeKth(fromArray(new int[]{1, 2, 4}), 3, 3)));
        System.out.println(toStr(insertBeforeKth(fromArray(new int[]{2, 3}), 1, 1)));
        System.out.println(toStr(insertBeforeKth(fromArray(new int[]{1, 2}), 9, 5)));
    }
}
