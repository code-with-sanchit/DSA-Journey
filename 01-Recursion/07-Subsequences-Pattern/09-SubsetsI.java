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

    // Optimal: recursive pick/not-pick carries running sum directly
    static void helper(int[] arr, int idx, int sum, List<Integer> res) {
        if (idx == arr.length) {
            res.add(sum);
            return;
        }
        helper(arr, idx + 1, sum + arr[idx], res);
        helper(arr, idx + 1, sum, res);
    }

    static List<Integer> subsetSumsOptimal(int[] arr) {
        List<Integer> res = new ArrayList<>();
        if (arr == null) {
            return res;
        }
        helper(arr, 0, 0, res);
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(subsetSumsBrute(new int[]{2, 3}));
        System.out.println(subsetSumsOptimal(new int[]{5, 2, 1}));
        System.out.println(subsetSumsOptimal(new int[0]));
    }
}
