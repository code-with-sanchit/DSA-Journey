/**
 * Problem: Build and print a doubly linked list from an array
 * Difficulty: Easy
 * Pattern: Doubly Linked List Basics
 * Approach: Connect each new node with both prev and next pointers.
 * TC: O(N)
 * SC: O(N)
 */

class IntroductionToDLL {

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

    // Construct and traverse DLL in forward order
    static void show(int[] arr) {
        DNode head = fromArray(arr);
        System.out.println(toStr(head));
    }

    public static void main(String[] args) {
        show(new int[]{1, 2, 3, 4});
        show(new int[]{42});
        show(new int[0]);
    }
}
