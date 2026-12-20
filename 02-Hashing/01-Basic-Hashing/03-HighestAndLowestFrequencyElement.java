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
}
