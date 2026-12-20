/**
 * Problem: Implement a Stack using a single FIFO Queue
 * Difficulty: Easy
 * Pattern: Queue Rotation
 * Approach: On push, enqueue x and rotate previous elements behind it so newest element stays at front.
 * TC: O(N) push, O(1) pop/peek
 * SC: O(N)
 */

import java.util.LinkedList;
import java.util.Queue;

class StackUsingQueue {

    private Queue<Integer> q = new LinkedList<>();

    // Optimal single-queue approach: rotate older items behind newly pushed value
    void push(int x) {
        q.offer(x);
        for (int i = 0; i < q.size() - 1; i++) {
            q.offer(q.poll());
        }
    }

    int pop() {
        return q.isEmpty() ? -1 : q.poll();
    }

    int peek() {
        return q.isEmpty() ? -1 : q.peek();
    }

    boolean isEmpty() {
        return q.isEmpty();
    }

    public static void main(String[] args) {
        StackUsingQueue st = new StackUsingQueue();
        st.push(1); st.push(2); st.push(3);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.peek());
    }
}
