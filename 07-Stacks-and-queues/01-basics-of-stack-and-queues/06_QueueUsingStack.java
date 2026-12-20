/**
 * Problem: Implement a FIFO Queue using two LIFO stacks
 * Difficulty: Easy
 * Pattern: Lazy Two-Stack Transfer
 * Approach: Push into input stack; move elements to output stack only when output stack is empty.
 * TC: O(1) amortized enqueue/dequeue/peek
 * SC: O(N)
 */

import java.util.Stack;

class QueueUsingStack {

    private Stack<Integer> in = new Stack<>();
    private Stack<Integer> out = new Stack<>();

    private void shiftIfNeeded() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
    }

    // Optimal amortized approach: transfer in->out lazily
    void enqueue(int x) {
        in.push(x);
    }

    int dequeue() {
        shiftIfNeeded();
        return out.isEmpty() ? -1 : out.pop();
    }

    int peek() {
        shiftIfNeeded();
        return out.isEmpty() ? -1 : out.peek();
    }

    boolean isEmpty() {
        return in.isEmpty() && out.isEmpty();
    }

    public static void main(String[] args) {
        QueueUsingStack q = new QueueUsingStack();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println(q.peek());
        System.out.println(q.dequeue());
        q.enqueue(4);
        System.out.println(q.dequeue() + " " + q.dequeue() + " " + q.dequeue());
    }
}
