/**
 * Problem: Search for a target value in a singly linked list
 * Difficulty: Easy
 * Pattern: Linked List Traversal
 * Approach: Check recursively as brute, or scan iteratively for O(1) extra space.
 * TC: O(N)
 * SC: O(N) recursive, O(1) iterative
 */

class SearchInLinkedList {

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

    // Brute: recursive search
    static boolean searchRec(Node head, int target) {
        if (head == null) return false;
        if (head.data == target) return true;
        return searchRec(head.next, target);
    }

    // Optimal: iterative scan
    static boolean searchIter(Node head, int target) {
        Node cur = head;
        while (cur != null) {
            if (cur.data == target) return true;
            cur = cur.next;
        }
        return false;
    }

    public static void main(String[] args) {
        Node h = fromArray(new int[]{5, 10, 15, 20});
        System.out.println(searchRec(h, 15));
        System.out.println(searchIter(h, 99));
        System.out.println(searchIter(null, 5));
    }
}
