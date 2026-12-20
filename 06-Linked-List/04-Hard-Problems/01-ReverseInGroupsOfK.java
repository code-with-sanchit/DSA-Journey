/**
 * Problem: Reverse nodes of a linked list in groups of size K (leave trailing < K nodes unchanged)
 * Difficulty: Hard
 * Pattern: Chunk Reversal Simulation
 * Approach: Find each Kth node, detach the chunk, reverse it, and reconnect to previous tail and next head.
 * TC: O(N)
 * SC: O(1)
 */

class ReverseInGroupsOfK {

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

    static Node getKth(Node start, int k) {
        Node cur = start;
        for (int i = 1; i < k && cur != null; i++) cur = cur.next;
        return cur;
    }

    static Node reverse(Node head) {
        Node prev = null, cur = head;
        while (cur != null) {
            Node front = cur.next;
            cur.next = prev;
            prev = cur;
            cur = front;
        }
        return prev;
    }

    // Optimal: iteratively reverse each complete group of k nodes
    static Node reverseKGroup(Node head, int k) {
        if (head == null || k <= 1) return head;
        Node cur = head;
        Node prevLast = null;
        Node newHead = head;
        while (cur != null) {
            Node kth = getKth(cur, k);
            if (kth == null) {
                if (prevLast != null) prevLast.next = cur;
                break;
            }
            Node nextGroup = kth.next;
            kth.next = null;
            reverse(cur);
            if (cur == head) {
                newHead = kth;
            } else {
                prevLast.next = kth;
            }
            prevLast = cur;
            cur = nextGroup;
        }
        return newHead;
    }

    public static void main(String[] args) {
        System.out.println(toStr(reverseKGroup(fromArray(new int[]{1, 2, 3, 4, 5}), 2)));
        System.out.println(toStr(reverseKGroup(fromArray(new int[]{1, 2, 3, 4, 5}), 3)));
        System.out.println(toStr(reverseKGroup(fromArray(new int[]{1, 2}), 5)));
    }
}
