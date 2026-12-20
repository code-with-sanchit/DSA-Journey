/**
 * Problem: Find the element that appears once when all others appear twice
 * Difficulty: Easy
 * Pattern: Bitwise XOR
 * Approach: Count each value with nested loops as brute, HashMap counts as better, XOR all elements as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

import java.util.HashMap;
import java.util.Map;

class FindTheSingleNumber {

    // Brute: count frequency of every element with nested loops
    static int singleBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;
            for (int val : arr) {
                if (val == arr[i]) {
                    cnt++;
                }
            }
            if (cnt == 1) {
                return arr[i];
            }
        }
        return -1;
    }

    // Better: use HashMap to count occurrences
    static int singleBetter(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        Map<Integer, Integer> freq = new HashMap<>();
        for (int val : arr) {
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }
        for (int val : arr) {
            if (freq.get(val) == 1) {
                return val;
            }
        }
        return -1;
    }

    // Optimal: equal pairs cancel out under XOR
    static int singleOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int xor = 0;
        for (int val : arr) {
            xor ^= val;
        }
        return xor;
    }

    public static void main(String[] args) {
        System.out.println(singleBrute(new int[]{4, 1, 2, 1, 2}));
        System.out.println(singleBetter(new int[]{2, 2, 1}));
        System.out.println(singleOptimal(new int[]{9}));
    }
}
