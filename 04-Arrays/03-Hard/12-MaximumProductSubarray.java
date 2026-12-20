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

    // Optimal: take max over prefix and suffix products, resetting on zero
    static int maxProductOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int n = arr.length;
        int prefix = 1, suffix = 1;
        int best = arr[0];
        for (int i = 0; i < n; i++) {
            if (prefix == 0) prefix = 1;
            if (suffix == 0) suffix = 1;
            prefix *= arr[i];
            suffix *= arr[n - 1 - i];
            best = Math.max(best, Math.max(prefix, suffix));
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxProductBrute(new int[]{2, 3, -2, 4}));
        System.out.println(maxProductOptimal(new int[]{-2, 0, -1}));
        System.out.println(maxProductOptimal(new int[]{1, 2, -3, 0, -4, -5}));
    }
}
