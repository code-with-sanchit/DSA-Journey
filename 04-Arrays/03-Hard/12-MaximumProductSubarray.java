/**
 * Problem: Find the maximum product of a contiguous non-empty subarray
 * Difficulty: Medium
 * Pattern: Prefix / Suffix Product
 * Approach: Nested running product as brute, or track prefix and suffix products resetting to 1 after 0.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1)
 */

class MaximumProductSubarray {

    // Brute: compute product for every subarray [i..j]
    static int maxProductBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int best = arr[0];
        for (int i = 0; i < arr.length; i++) {
            int prod = 1;
            for (int j = i; j < arr.length; j++) {
                prod *= arr[j];
                if (prod > best) {
                    best = prod;
                }
            }
        }
        return best;
    }
}
