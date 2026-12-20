/**
 * Problem: Sort a linked list containing only 0s, 1s, and 2s
 * Difficulty: Easy
 * Pattern: Dummy Head Partitioning
 * Approach: Count 0/1/2 frequencies and overwrite data as brute, or stitch three dummy chains in one pass.
 * TC: O(N)
 * SC: O(1)
 */

class Sort0s1s2sLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
        Node(int data, Node next) { this.data = data; this.next = next; }
    }

    static Node fromArray(int[] arr) {
        if (arr == null || arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node cur = head;
        for (int i = 1; i < arr.length; i++) {
            cur.next = new Node(arr[i]);
            cur = cur.next;
        }
        return head;
    }

    static String toStr(Node head) {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.data).append(" -> ");
            cur = cur.next;
        }
        return sb.append("null").toString();
    }

    // Brute: two passes counting values then overwriting node data
    static Node sortBrute(Node head) {
        if (head == null || head.next == null) return head;
        int c0 = 0, c1 = 0, c2 = 0;
        for (Node c = head; c != null; c = c.next) {
            if (c.data == 0) c0++;
            else if (c.data == 1) c1++;
            else c2++;
        }
        Node cur = head;
        while (c0-- > 0) { cur.data = 0; cur = cur.next; }
        while (c1-- > 0) { cur.data = 1; cur = cur.next; }
        while (c2-- > 0) { cur.data = 2; cur = cur.next; }
        return head;
    }

    // Optimal: single pass splitting nodes into zero, one, and two chains
    static Node sortOptimal(Node head) {
        if (head == null || head.next == null) return head;
        Node zHead = new Node(-1), oHead = new Node(-1), tHead = new Node(-1);
        Node z = zHead, o = oHead, t = tHead;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.data == 0) { z.next = cur; z = z.next; }
            else if (cur.data == 1) { o.next = cur; o = o.next; }
            else { t.next = cur; t = t.next; }
        }
        z.next = (oHead.next != null) ? oHead.next : tHead.next;
        o.next = tHead.next;
        t.next = null;
        return zHead.next;
    }

    public static void main(String[] args) {
        System.out.println(toStr(sortBrute(fromArray(new int[]{1, 2, 0, 1, 2, 0}))));
        System.out.println(toStr(sortOptimal(fromArray(new int[]{2, 2, 0, 1}))));
        System.out.println(toStr(sortOptimal(fromArray(new int[]{2, 0}))));
    }
}
