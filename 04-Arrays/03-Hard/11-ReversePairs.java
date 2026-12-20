/**
 * Problem: Count pairs (i, j) where i < j and arr[i] > 2 * arr[j]
 * Difficulty: Hard
 * Pattern: Merge Sort + Two Pointer Count
 * Approach: Check every pair with long math as brute, or count reverse pairs before merging each sorted half pair.
 * TC: O(N^2) brute, O(N log N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Arrays;

class ReversePairs {

    // Brute: check all pairs using long to avoid 2 * arr[j] overflow
    static int reversePairsBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if ((long) arr[i] > 2L * arr[j]) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
