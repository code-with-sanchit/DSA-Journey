/**
 * Problem: Count the frequency of every element in an array
 * Difficulty: Easy
 * Pattern: Hashing / Frequency Map
 * Approach: Count via nested loops with visited flags as brute, or a single pass with HashMap.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

class CountingFrequenciesOfArrayElements {

    // Brute: nested loop skipping already counted indices
    static Map<Integer, Integer> countBrute(int[] arr) {
        Map<Integer, Integer> res = new LinkedHashMap<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        boolean[] visited = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) {
                continue;
            }
            int cnt = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] == arr[i]) {
                    visited[j] = true;
                    cnt++;
                }
            }
            res.put(arr[i], cnt);
        }
        return res;
    }

    // Optimal: single pass frequency count with HashMap
    static Map<Integer, Integer> countOptimal(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        if (arr == null || arr.length == 0) {
            return freq;
        }
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        return freq;
    }

    public static void main(String[] args) {
        int[] a1 = {10, 5, 10, 15, 10, 5};
        System.out.println("brute: " + countBrute(a1));
        System.out.println("optimal: " + countOptimal(a1));
        System.out.println("empty: " + countOptimal(new int[0]));
    }
}
