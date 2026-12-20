/**
 * Problem: Demonstrate Java PriorityQueue usage as both min-heap and max-heap
 * Difficulty: Easy
 * Pattern: Priority Queue Basics
 * Approach: Use default natural ordering for min-heap and reverse comparator for max-heap.
 * TC: O(log N) offer/poll, O(1) peek
 * SC: O(N)
 */

import java.util.Collections;
import java.util.PriorityQueue;

class IntroductionToPriorityQueue {

    // Min-heap and max-heap basic operations
    static int[] demoMinMax(int[] arr) {
        if (arr == null || arr.length == 0) return new int[]{-1, -1};
        PriorityQueue<Integer> minH = new PriorityQueue<>();
        PriorityQueue<Integer> maxH = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            minH.offer(num);
            maxH.offer(num);
        }
        return new int[]{minH.peek(), maxH.peek()};
    }

    public static void main(String[] args) {
        int[] r = demoMinMax(new int[]{5, 1, 9, 3, 7});
        System.out.println("min=" + r[0] + " max=" + r[1]);
        int[] r2 = demoMinMax(new int[]{42});
        System.out.println("single min=" + r2[0] + " max=" + r2[1]);
    }
}
