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

    // Optimal (unbounded keys): HashMap handles large and negative values
    static Map<Integer, Integer> buildMap(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        if (arr == null) {
            return map;
        }
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return map;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 1, 3, 3, 12};
        System.out.println("brute 3: " + queryBrute(arr, 3));
        int[] table = buildTable(arr, 15);
        System.out.println("table 1: " + table[1]);
        System.out.println("map 12: " + buildMap(arr).getOrDefault(12, 0));
    }
}
