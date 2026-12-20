/**
 * Problem: Insert a new node before the tail of a doubly linked list
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Handle empty/single node list, otherwise walk to tail and splice new node before tail.
 * TC: O(N)
 * SC: O(1)
 */

class InsertBeforeTailOfDLL {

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

    // Optimal: splice new node between tail.prev and tail
    static DNode insertBeforeTail(DNode head, int val) {
        DNode node = new DNode(val);
        if (head == null) return node;
        if (head.next == null) {
            node.next = head;
            head.prev = node;
            return node;
        }
        DNode tail = head;
        while (tail.next != null) tail = tail.next;
        DNode back = tail.prev;
        back.next = node;
        node.prev = back;
        node.next = tail;
        tail.prev = node;
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(insertBeforeTail(fromArray(new int[]{1, 2, 4}), 3)));
        System.out.println(toStr(insertBeforeTail(fromArray(new int[]{10}), 5)));
        System.out.println(toStr(insertBeforeTail(null, 7)));
    }
}
