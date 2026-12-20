/**
 * Problem: Find the elements with the highest and lowest frequencies in an array
 * Difficulty: Easy
 * Pattern: Hashing
 * Approach: Count each element with nested loops for brute, or build a HashMap and scan entries once.
 *           Returns {maxFreqElement, minFreqElement}, or {-1, -1} for empty input.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class HighestAndLowestFrequencyElement {

    // Brute: count occurrences with nested loops
    static int[] highLowBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int n = arr.length;
        boolean[] vis = new boolean[n];
        int maxFreq = 0, minFreq = n + 1;
        int maxEle = arr[0], minEle = arr[0];
        for (int i = 0; i < n; i++) {
            if (vis[i]) {
                continue;
            }
            int cnt = 1;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] == arr[i]) {
                    vis[j] = true;
                    cnt++;
                }
            }
            if (cnt > maxFreq) {
                maxFreq = cnt;
                maxEle = arr[i];
            }
            if (cnt < minFreq) {
                minFreq = cnt;
                minEle = arr[i];
            }
        }
        return new int[]{maxEle, minEle};
    }

    // Optimal: frequency map then one pass over entries
    static int[] highLowOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        int maxFreq = 0, minFreq = arr.length + 1;
        int maxEle = arr[0], minEle = arr[0];
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int val = e.getKey();
            int f = e.getValue();
            if (f > maxFreq) {
                maxFreq = f;
                maxEle = val;
            }
            if (f < minFreq) {
                minFreq = f;
                minEle = val;
            }
        }
        return new int[]{maxEle, minEle};
    }

    public static void main(String[] args) {
        int[] a1 = {10, 5, 10, 15, 10, 5};
        System.out.println("brute: " + Arrays.toString(highLowBrute(a1)));
        System.out.println("optimal: " + Arrays.toString(highLowOptimal(a1)));
        System.out.println("empty: " + Arrays.toString(highLowOptimal(new int[0])));
    }
}
