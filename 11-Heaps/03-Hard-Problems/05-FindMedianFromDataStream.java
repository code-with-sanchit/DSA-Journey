/**
 * Problem: Maintain running median of a stream of integers
 * Difficulty: Hard
 * Pattern: Two Heaps (Max-Heap Left + Min-Heap Right)
 * Approach: Keep smaller half in max-heap and larger half in min-heap balanced within 1 element.
 * TC: O(log N) addNum, O(1) findMedian
 * SC: O(N)
 */

import java.util.Collections;
import java.util.PriorityQueue;

class FindMedianFromDataStream {

    private final PriorityQueue<Integer> left = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> right = new PriorityQueue<>();

    // Optimal two-heap balancing
    void addNum(int num) {
        left.offer(num);
        right.offer(left.poll());
        if (right.size() > left.size()) {
            left.offer(right.poll());
        }
    }

    double findMedian() {
        if (left.isEmpty()) return -1;
        if (left.size() > right.size()) return left.peek();
        return (left.peek() + right.peek()) / 2.0;
    }

    public static void main(String[] args) {
        FindMedianFromDataStream mf = new FindMedianFromDataStream();
        mf.addNum(1); mf.addNum(2);
        System.out.println(mf.findMedian());
        mf.addNum(3);
        System.out.println(mf.findMedian());
        mf.addNum(10);
        System.out.println(mf.findMedian());
    }
}
