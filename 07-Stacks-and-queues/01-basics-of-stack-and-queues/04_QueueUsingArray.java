/**
 * Problem: Implement a Queue using a circular array
 * Difficulty: Easy
 * Pattern: Circular Buffer
 * Approach: Use front, rear, and count modulo capacity so enqueue and dequeue run in O(1).
 * TC: O(1) for all operations
 * SC: O(N)
 */

class QueueUsingArray {

    private int[] arr;
    private int front = 0, rear = 0, count = 0;

    QueueUsingArray(int cap) {
        arr = new int[Math.max(1, cap)];
    }

    // Optimal: circular indices avoid shifting elements
    boolean enqueue(int x) {
        if (count == arr.length) return false;
        arr[rear] = x;
        rear = (rear + 1) % arr.length;
        count++;
        return true;
    }

    int dequeue() {
        if (count == 0) return -1;
        int val = arr[front];
        front = (front + 1) % arr.length;
        count--;
        return val;
    }

    int peek() {
        return (count == 0) ? -1 : arr[front];
    }

    boolean isEmpty() {
        return count == 0;
    }

    public static void main(String[] args) {
        QueueUsingArray q = new QueueUsingArray(3);
        q.enqueue(10); q.enqueue(20);
        System.out.println(q.dequeue());
        q.enqueue(30); q.enqueue(40);
        System.out.println(q.peek());
        System.out.println(q.dequeue() + " " + q.dequeue());
    }
}
