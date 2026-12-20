/**
 * Problem: Implement a binary min-heap and max-heap from scratch using dynamic arrays
 * Difficulty: Medium
 * Pattern: Binary Heap Array Representation
 * Approach: Use parent=(i-1)/2, left=2i+1, right=2i+2 with siftUp on insert and siftDown on extract.
 * TC: O(log N) push/pop, O(1) peek
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;

class MinHeapAndMaxHeapImplementation {

    // Min-Heap implementation
    static class MinHeap {
        private final List<Integer> data = new ArrayList<>();

        void push(int val) {
            data.add(val);
            int i = data.size() - 1;
            while (i > 0) {
                int p = (i - 1) / 2;
                if (data.get(p) <= data.get(i)) break;
                swap(i, p);
                i = p;
            }
        }

        int pop() {
            if (data.isEmpty()) return -1;
            int top = data.get(0);
            int last = data.remove(data.size() - 1);
            if (!data.isEmpty()) {
                data.set(0, last);
                siftDown(0);
            }
            return top;
        }

        private void siftDown(int i) {
            int n = data.size();
            while (true) {
                int l = 2 * i + 1, r = 2 * i + 2, best = i;
                if (l < n && data.get(l) < data.get(best)) best = l;
                if (r < n && data.get(r) < data.get(best)) best = r;
                if (best == i) break;
                swap(i, best);
                i = best;
            }
        }

        private void swap(int i, int j) {
            int t = data.get(i);
            data.set(i, data.get(j));
            data.set(j, t);
        }
    }

    // Max-Heap implementation
    static class MaxHeap {
        private final List<Integer> data = new ArrayList<>();

        void push(int val) {
            data.add(val);
            int i = data.size() - 1;
            while (i > 0) {
                int p = (i - 1) / 2;
                if (data.get(p) >= data.get(i)) break;
                swap(i, p);
                i = p;
            }
        }

        int pop() {
            if (data.isEmpty()) return -1;
            int top = data.get(0);
            int last = data.remove(data.size() - 1);
            if (!data.isEmpty()) {
                data.set(0, last);
                siftDown(0);
            }
            return top;
        }

        private void siftDown(int i) {
            int n = data.size();
            while (true) {
                int l = 2 * i + 1, r = 2 * i + 2, best = i;
                if (l < n && data.get(l) > data.get(best)) best = l;
                if (r < n && data.get(r) > data.get(best)) best = r;
                if (best == i) break;
                swap(i, best);
                i = best;
            }
        }

        private void swap(int i, int j) {
            int t = data.get(i);
            data.set(i, data.get(j));
            data.set(j, t);
        }
    }

    public static void main(String[] args) {
        MinHeap mn = new MinHeap();
        for (int x : new int[]{5, 2, 8, 1}) mn.push(x);
        System.out.println("min pop: " + mn.pop() + ", " + mn.pop());

        MaxHeap mx = new MaxHeap();
        for (int x : new int[]{5, 2, 8, 1}) mx.push(x);
        System.out.println("max pop: " + mx.pop() + ", " + mx.pop());
    }
}
