/**
 * Problem: Find the element appearing more than N/2 times (or -1 if none)
 * Difficulty: Easy
 * Pattern: Boyer-Moore Voting Algorithm
 * Approach: Count each value with nested loops as brute, HashMap counts as better, Boyer-Moore voting as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

import java.util.HashMap;
import java.util.Map;

class MajorityElementNByTwo {

    // Brute: count frequency of each element with nested loops
    static int majorityBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int cnt = 0;
            for (int num : arr) {
                if (num == arr[i]) {
                    cnt++;
                }
            }
            if (cnt > n / 2) {
                return arr[i];
            }
        }
        return -1;
    }

    // Better: HashMap frequency count
    static int majorityBetter(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        Map<Integer, Integer> freq = new HashMap<>();
        int need = arr.length / 2;
        for (int num : arr) {
            int cnt = freq.getOrDefault(num, 0) + 1;
            if (cnt > need) {
                return num;
            }
            freq.put(num, cnt);
        }
        return -1;
    }

    // Optimal: Boyer-Moore voting plus verification pass
    static int majorityOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int candidate = 0;
        int count = 0;
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }
        int freq = 0;
        for (int num : arr) {
            if (num == candidate) {
                freq++;
            }
        }
        return (freq > arr.length / 2) ? candidate : -1;
    }

    public static void main(String[] args) {
        System.out.println(majorityBrute(new int[]{2, 2, 1, 1, 1, 2, 2}));
        System.out.println(majorityBetter(new int[]{3, 2, 3}));
        System.out.println(majorityOptimal(new int[]{1, 2, 3, 4}));
    }
}
