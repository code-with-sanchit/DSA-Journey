/**
 * Problem: Add two non-negative numbers stored in reverse digit order as linked lists
 * Difficulty: Medium
 * Pattern: Dummy Head + Carry Simulation
 * Approach: Traverse both lists simultaneously summing digits and carry into a new result list.
 *           Only one optimal linear pass exists.
 * TC: O(max(M, N))
 * SC: O(max(M, N)) for result list
 */

class AddTwoNumbers {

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

    // Optimal: simulate elementary addition digit by digit with carry
    static Node addTwoNumbers(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node cur = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry > 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.data; l1 = l1.next; }
            if (l2 != null) { sum += l2.data; l2 = l2.next; }
            carry = sum / 10;
            cur.next = new Node(sum % 10);
            cur = cur.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println(toStr(addTwoNumbers(fromArray(new int[]{2, 4, 3}), fromArray(new int[]{5, 6, 4}))));
        System.out.println(toStr(addTwoNumbers(fromArray(new int[]{9, 9, 9}), fromArray(new int[]{1}))));
        System.out.println(toStr(addTwoNumbers(fromArray(new int[]{0}), fromArray(new int[]{0}))));
    }
}
