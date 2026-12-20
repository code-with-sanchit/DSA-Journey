/**
 * Problem: Delete a given non-head node reference in a doubly linked list in O(1)
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Reconnect node.prev and node.next directly around the given node.
 * TC: O(1)
 * SC: O(1)
 */

class DeleteGivenNodeOfDLL {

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

    // Optimal: relink neighbors around target node in constant time
    static void deleteNode(DNode node) {
        if (node == null) return;
        DNode back = node.prev;
        DNode front = node.next;
        if (back != null) back.next = front;
        if (front != null) front.prev = back;
        node.prev = null;
        node.next = null;
    }

    public static void main(String[] args) {
        DNode h = fromArray(new int[]{1, 2, 3, 4});
        deleteNode(h.next.next);
        System.out.println(toStr(h));

        DNode h2 = fromArray(new int[]{10, 20, 30});
        deleteNode(h2.next);
        System.out.println(toStr(h2));

        DNode h3 = fromArray(new int[]{5, 6});
        deleteNode(h3.next);
        System.out.println(toStr(h3));
    }
}
