/**
 * Problem: Implement a fixed-size Stack using an array
 * Difficulty: Easy
 * Pattern: Array-Backed Stack
 * Approach: Track top index starting at -1; push increments and writes, pop decrements, peek reads top.
 *           Returns -1 on underflow/empty instead of throwing.
 * TC: O(1) for push, pop, peek, isEmpty
 * SC: O(N)
 */

class StackUsingArray {

    private int[] arr;
    private int top;

    StackUsingArray(int cap) {
        arr = new int[Math.max(1, cap)];
        top = -1;
    }

    // Optimal: O(1) push, pop, peek, size using top pointer
    boolean push(int x) {
        if (top == arr.length - 1) return false;
        arr[++top] = x;
        return true;
    }

    int pop() {
        if (top == -1) return -1;
        return arr[top--];
    }

    int peek() {
        return (top == -1) ? -1 : arr[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    public static void main(String[] args) {
        StackUsingArray st = new StackUsingArray(3);
        st.push(10); st.push(20);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.pop() + " empty=" + st.isEmpty());
    }
}
