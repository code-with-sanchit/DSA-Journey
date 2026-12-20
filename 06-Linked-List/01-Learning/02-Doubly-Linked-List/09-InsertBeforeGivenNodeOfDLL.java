/**
 * Problem: Insert a new value immediately before a given non-head DLL node in O(1)
 * Difficulty: Easy
 * Pattern: DLL Pointer Rewiring
 * Approach: Update the four prev/next pointers between target.prev, newNode, and target.
 * TC: O(1)
 * SC: O(1)
 */

class InsertBeforeGivenNodeOfDLL {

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

    // Optimal: splice new node directly in front of given node
    static void insertBeforeNode(DNode target, int val) {
        if (target == null) return;
        DNode node = new DNode(val);
        DNode back = target.prev;
        if (back != null) back.next = node;
        node.prev = back;
        node.next = target;
        target.prev = node;
    }

    public static void main(String[] args) {
        DNode h = fromArray(new int[]{1, 2, 4});
        insertBeforeNode(h.next.next, 3);
        System.out.println(toStr(h));

        DNode h2 = fromArray(new int[]{10, 30});
        insertBeforeNode(h2.next, 20);
        System.out.println(toStr(h2));
    }
}
