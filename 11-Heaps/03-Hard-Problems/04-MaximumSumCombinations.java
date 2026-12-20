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

    // Optimal: sort both arrays and greedily expand (i-1, j) and (i, j-1)
    static List<Integer> topKOptimal(int[] a, int[] b, int k) {
        List<Integer> res = new ArrayList<>();
        if (a == null || b == null || a.length == 0 || b.length == 0 || k <= 0) return res;
        int[] sa = Arrays.copyOf(a, a.length);
        int[] sb = Arrays.copyOf(b, b.length);
        Arrays.sort(sa);
        Arrays.sort(sb);
        int n = sa.length, m = sb.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        Set<Long> seen = new HashSet<>();
        pq.offer(new int[]{sa[n - 1] + sb[m - 1], n - 1, m - 1});
        seen.add(((long) (n - 1) << 32) | (m - 1));
        while (res.size() < k && !pq.isEmpty()) {
            int[] top = pq.poll();
            res.add(top[0]);
            int i = top[1], j = top[2];
            if (i - 1 >= 0 && seen.add(((long) (i - 1) << 32) | j)) {
                pq.offer(new int[]{sa[i - 1] + sb[j], i - 1, j});
            }
            if (j - 1 >= 0 && seen.add(((long) i << 32) | (j - 1))) {
                pq.offer(new int[]{sa[i] + sb[j - 1], i, j - 1});
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(topKBrute(new int[]{3, 2}, new int[]{1, 4}, 2));
        System.out.println(topKOptimal(new int[]{4, 2, 5, 1}, new int[]{8, 0, 3, 5}, 3));
        System.out.println(topKOptimal(new int[]{1, 4, 2, 3}, new int[]{2, 5, 1, 6}, 4));
    }
}
