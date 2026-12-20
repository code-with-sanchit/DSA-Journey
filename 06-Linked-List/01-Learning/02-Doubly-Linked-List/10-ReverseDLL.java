/**
 * Problem: Reverse a doubly linked list
 * Difficulty: Easy
 * Pattern: In-Place Pointer Swap
 * Approach: Push values onto a stack and rewrite as brute, or swap prev/next pointers on each node in one pass.
 * TC: O(N)
 * SC: O(N) brute, O(1) optimal
 */

import java.util.Stack;

class ReverseDLL {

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

    // Brute: reverse node values using a stack
    static DNode reverseBrute(DNode head) {
        if (head == null || head.next == null) return head;
        Stack<Integer> st = new Stack<>();
        DNode cur = head;
        while (cur != null) {
            st.push(cur.data);
            cur = cur.next;
        }
        cur = head;
        while (cur != null) {
            cur.data = st.pop();
            cur = cur.next;
        }
        return head;
    }

    // Optimal: swap prev and next links on every node in one pass
    static DNode reverseOptimal(DNode head) {
        if (head == null || head.next == null) return head;
        DNode cur = head;
        DNode last = null;
        while (cur != null) {
            last = cur.prev;
            cur.prev = cur.next;
            cur.next = last;
            cur = cur.prev;
        }
        return last.prev;
    }

    public static void main(String[] args) {
        System.out.println(toStr(reverseBrute(fromArray(new int[]{1, 2, 3, 4}))));
        System.out.println(toStr(reverseOptimal(fromArray(new int[]{10, 20, 30}))));
        System.out.println(toStr(reverseOptimal(fromArray(new int[]{5}))));
    }
}
