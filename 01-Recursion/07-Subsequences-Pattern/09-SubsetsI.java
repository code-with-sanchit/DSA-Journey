/**
 * Problem: Return sorted sums of all possible subsets of an array
 * Difficulty: Easy
 * Pattern: Recursion / Bitmask
 * Approach: Enumerate all subset sums using bitmask or pick/not-pick recursion, then sort the result.
 * TC: O(n * 2^n) bitmask, O(2^n log(2^n)) sorting sums
 * SC: O(2^n) for output list
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SubsetsI {

    // Brute: compute sum for each bitmask from 0 to 2^n - 1
    static List<Integer> subsetSumsBrute(int[] arr) {
        List<Integer> res = new ArrayList<>();
        if (arr == null) {
            return res;
        }
        int n = arr.length;
        int total = 1 << n;
        for (int mask = 0; mask < total; mask++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += arr[i];
                }
            }
            res.add(sum);
        }
        Collections.sort(res);
        return res;
    }
}
