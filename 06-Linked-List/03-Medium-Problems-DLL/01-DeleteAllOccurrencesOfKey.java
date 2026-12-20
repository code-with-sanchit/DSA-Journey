/**
 * Problem: Delete all occurrences of a given key from a doubly linked list
 * Difficulty: Medium
 * Pattern: DLL In-Place Deletion
 * Approach: Walk through every node unlinking matches and updating head if needed.
 * TC: O(N)
 * SC: O(1)
 */

class DeleteAllOccurrencesOfKey {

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

    // Optimal: single pass unlinking every node whose data matches key
    static DNode deleteAll(DNode head, int key) {
        DNode cur = head;
        while (cur != null) {
            DNode nextNode = cur.next;
            if (cur.data == key) {
                if (cur == head) {
                    head = nextNode;
                }
                if (cur.prev != null) cur.prev.next = nextNode;
                if (nextNode != null) nextNode.prev = cur.prev;
            }
            cur = nextNode;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(deleteAll(fromArray(new int[]{10, 4, 10, 10, 6, 10}), 10)));
        System.out.println(toStr(deleteAll(fromArray(new int[]{5, 5, 5}), 5)));
        System.out.println(toStr(deleteAll(fromArray(new int[]{1, 2, 3}), 9)));
    }
}
