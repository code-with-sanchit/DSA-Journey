/**
 * Problem: Find two indices whose values sum to target (or return {-1, -1})
 * Difficulty: Easy
 * Pattern: HashMap / Two Pointers
 * Approach: Check all pairs as brute, sort + two pointers (on values/index pairs) as better, HashMap lookup as optimal.
 * TC: O(N^2) brute, O(N log N) better, O(N) optimal
 * SC: O(1) brute, O(N) better/optimal
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

class TwoSum {

    // Brute: try every pair of indices
    static int[] twoSumBrute(int[] arr, int target) {
        if (arr == null || arr.length < 2) {
            return new int[]{-1, -1};
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // Better: sort (value, index) pairs and scan with two pointers
    static int[] twoSumBetter(int[] arr, int target) {
        if (arr == null || arr.length < 2) {
            return new int[]{-1, -1};
        }
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }
        Arrays.sort(pairs, Comparator.comparingInt(p -> p[0]));
        int l = 0, r = n - 1;
        while (l < r) {
            int sum = pairs[l][0] + pairs[r][0];
            if (sum == target) {
                return new int[]{pairs[l][1], pairs[r][1]};
            } else if (sum < target) {
                l++;
            } else {
                r--;
            }
        }
        return new int[]{-1, -1};
    }

    // Optimal: store seen values and look up complement in O(1)
    static int[] twoSumOptimal(int[] arr, int target) {
        if (arr == null || arr.length < 2) {
            return new int[]{-1, -1};
        }
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int need = target - arr[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSumBrute(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(twoSumBetter(new int[]{3, 2, 4}, 6)));
        System.out.println(Arrays.toString(twoSumOptimal(new int[]{3, 3}, 6)));
    }
}
