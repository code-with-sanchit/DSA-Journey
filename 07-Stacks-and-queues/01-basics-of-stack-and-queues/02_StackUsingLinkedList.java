/**
 * Problem: Implement a dynamic Stack using a singly linked list
 * Difficulty: Easy
 * Pattern: Linked List Stack
 * Approach: Push and pop at the head so every operation runs in O(1) without traversing.
 * TC: O(1) for all operations
 * SC: O(N)
 */

class StackUsingLinkedList {

    static class Node {
        int val;
        Node next;
        Node(int val, Node next) { this.val = val; this.next = next; }
    }

    private Node head;

    // Optimal: insert and remove at head for O(1) stack ops
    void push(int x) {
        head = new Node(x, head);
    }

    int pop() {
        if (head == null) return -1;
        int val = head.val;
        head = head.next;
        return val;
    }

    int peek() {
        return (head == null) ? -1 : head.val;
    }

    boolean isEmpty() {
        return head == null;
    }

    public static void main(String[] args) {
        StackUsingLinkedList st = new StackUsingLinkedList();
        st.push(5); st.push(15);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.pop() + " empty=" + st.isEmpty());
    }
}
