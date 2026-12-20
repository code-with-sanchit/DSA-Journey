/**
 * Problem: Insert a new node before the head of a doubly linked list
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Link newNode.next to head and head.prev to newNode.
 * TC: O(1)
 * SC: O(1)
 */

class InsertBeforeHeadOfDLL {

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

    // Optimal: attach new node before head
    static DNode insertBeforeHead(DNode head, int val) {
        DNode node = new DNode(val);
        if (head == null) return node;
        node.next = head;
        head.prev = node;
        return node;
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertBeforeHead(fromArray(new int[]{2, 3, 4}), 1)));
        System.out.println(toStr(insertBeforeHead(null, 5)));
        System.out.println(toStr(insertBeforeHead(fromArray(new int[]{9}), 8)));
    }
}
