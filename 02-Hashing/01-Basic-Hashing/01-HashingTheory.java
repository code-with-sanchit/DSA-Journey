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
}
