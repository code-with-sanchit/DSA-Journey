/**
 * Problem: Demonstrate frequency counting with linear scan, array hashing, and HashMap
 * Difficulty: Easy
 * Pattern: Hashing Fundamentals
 * Approach: Compare repeated scanning, direct array indexing for small keys, and HashMap for arbitrary keys.
 * TC: O(N * Q) brute, O(N + Q) better/optimal
 * SC: O(1) brute, O(maxVal) array hash, O(N) HashMap
 */

import java.util.HashMap;
import java.util.Map;

class HashingTheory {

    // Brute: scan whole array for each query
    static int countBrute(int[] arr, int target) {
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

    // Better: direct frequency array when keys stay in [0..maxVal]
    static int[] buildArrayHash(int[] arr, int maxVal) {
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

    // Optimal (general keys): HashMap handles large or negative integers
    static Map<Integer, Integer> buildMapHash(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        if (arr == null) {
            return freq;
        }
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        return freq;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2, 1};
        System.out.println("brute count of 1: " + countBrute(arr, 1));
        int[] table = buildArrayHash(arr, 10);
        System.out.println("array hash of 2: " + table[2]);
        Map<Integer, Integer> map = buildMapHash(new int[]{-5, 1000000, -5, 2});
        System.out.println("map hash of -5: " + map.getOrDefault(-5, 0));
    }
}
