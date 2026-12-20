/**
 * Problem: Implement a dynamic Queue using a singly linked list
 * Difficulty: Easy
 * Pattern: Linked List Queue
 * Approach: Keep both front and rear pointers so enqueue at rear and dequeue at front run in O(1).
 * TC: O(1) for all operations
 * SC: O(N)
 */

class QueueUsingLinkedList {

    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    private Node front, rear;

    // Optimal: append at rear and pop at front
    void enqueue(int x) {
        Node node = new Node(x);
        if (rear == null) {
            front = rear = node;
            return;
        }
        rear.next = node;
        rear = node;
    }

    int dequeue() {
        if (front == null) return -1;
        int val = front.val;
        front = front.next;
        if (front == null) rear = null;
        return val;
    }

    int peek() {
        return (front == null) ? -1 : front.val;
    }

    boolean isEmpty() {
        return front == null;
    }

    public static void main(String[] args) {
        QueueUsingLinkedList q = new QueueUsingLinkedList();
        q.enqueue(1); q.enqueue(2);
        System.out.println(q.peek());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue() + " empty=" + q.isEmpty());
    }
}
