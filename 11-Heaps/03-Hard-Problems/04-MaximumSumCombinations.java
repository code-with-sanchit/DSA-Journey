/**
 * Problem: Find the top K largest pair sums taking one element from array A and one from array B
 * Difficulty: Medium
 * Pattern: Sorting + Max-Heap + Visited Set
 * Approach: Compute all N^2 sums as brute, or sort both arrays descending and expand top neighbors with max-heap.
 * TC: O(N^2 log N) brute, O(N log N + K log K) optimal
 * SC: O(N^2) brute, O(K) optimal
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

class MaximumSumCombinations {

    // Brute: generate all pair sums and sort descending
    static List<Integer> topKBrute(int[] a, int[] b, int k) {
        List<Integer> res = new ArrayList<>();
        if (a == null || b == null || k <= 0) return res;
        List<Integer> all = new ArrayList<>();
        for (int x : a) for (int y : b) all.add(x + y);
        all.sort(Collections.reverseOrder());
        for (int i = 0; i < Math.min(k, all.size()); i++) res.add(all.get(i));
        return res;
    }
}
