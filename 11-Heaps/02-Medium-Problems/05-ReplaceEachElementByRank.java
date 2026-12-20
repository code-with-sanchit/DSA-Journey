/**
 * Problem: Replace each array element by its 1-based rank in sorted distinct order
 * Difficulty: Easy
 * Pattern: Sorting + Rank HashMap
 * Approach: Sort a copy, assign incrementing rank to each new distinct value, then map original array.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class ReplaceEachElementByRank {

    // Optimal: sort copy and assign ranks via HashMap
    static int[] arrayRank(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);
        Map<Integer, Integer> rank = new HashMap<>();
        int r = 1;
        for (int num : sorted) {
            if (!rank.containsKey(num)) {
                rank.put(num, r++);
            }
        }
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) res[i] = rank.get(arr[i]);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(arrayRank(new int[]{20, 15, 26, 2, 98, 6})));
        System.out.println(Arrays.toString(arrayRank(new int[]{1, 5, 8, 15, 8, 25, 9})));
        System.out.println(Arrays.toString(arrayRank(new int[0])));
    }
}
