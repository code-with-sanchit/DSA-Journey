/**
 * Problem: Count pairs (i, j) such that i < j and arr[i] > arr[j]
 * Difficulty: Hard
 * Pattern: Merge Sort Divide and Conquer
 * Approach: Check every pair as brute, or count inversions while merging two sorted halves.
 * TC: O(N^2) brute, O(N log N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Arrays;

class CountInversions {

    // Brute: double loop comparing every pair
    static long countBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        long cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
