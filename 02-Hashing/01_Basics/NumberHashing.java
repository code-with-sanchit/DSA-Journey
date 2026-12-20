/**
 * Problem: Answer frequency queries for integers in an array
 * Difficulty: Easy
 * Pattern: Array Hashing / HashMap
 * Approach: Scan per query as brute, precompute an array table for bounded values, or use HashMap for any range.
 * TC: O(N * Q) brute, O(N + Q) better/optimal
 * SC: O(maxVal) better, O(N) optimal
 */

import java.util.HashMap;
import java.util.Map;

class NumberHashing {

    // Brute: scan array for each query
    static int queryBrute(int[] arr, int target) {
        if (arr == null) {
            return 0;
        }
        int cnt = 0;
        for (int num : arr) {
            if (num == target) {
                cnt++;
            }
        }
        return cnt;
    }

    // Better: direct frequency array for small non-negative range
    static int[] buildTable(int[] arr, int maxVal) {
        if (arr == null || maxVal < 0) {
            return new int[0];
        }
        int[] freq = new int[maxVal + 1];
        for (int num : arr) {
            if (num >= 0 && num <= maxVal) {
                freq[num]++;
            }
        }
        return freq;
    }
}
