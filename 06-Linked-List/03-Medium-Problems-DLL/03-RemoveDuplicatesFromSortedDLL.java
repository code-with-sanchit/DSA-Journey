/**
 * Problem: Remove duplicate values from a sorted doubly linked list
 * Difficulty: Easy
 * Pattern: In-Place Pointer Skipping
 * Approach: For each distinct node, skip ahead past equal nodes and relink both next and prev pointers.
 * TC: O(N)
 * SC: O(1)
 */

class RemoveDuplicatesFromSortedDLL {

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

    // Optimal: single pass skipping adjacent duplicate nodes
    static DNode removeDuplicates(DNode head) {
        DNode cur = head;
        while (cur != null && cur.next != null) {
            DNode nextNode = cur.next;
            while (nextNode != null && nextNode.data == cur.data) {
                nextNode = nextNode.next;
            }
            cur.next = nextNode;
            if (nextNode != null) {
                nextNode.prev = cur;
            }
            cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(toStr(removeDuplicates(fromArray(new int[]{1, 1, 1, 2, 3, 3, 4}))));
        System.out.println(toStr(removeDuplicates(fromArray(new int[]{5, 5, 5}))));
        System.out.println(toStr(removeDuplicates(null)));
    }
}
