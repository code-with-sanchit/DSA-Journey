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
}
