/**
 * Problem: Find the maximum possible sum of a contiguous non-empty subarray
 * Difficulty: Medium
 * Pattern: Kadane's Algorithm
 * Approach: Triple loop sum as brute, running sum nested loop as better, Kadane single pass as optimal.
 * TC: O(N^3) brute, O(N^2) better, O(N) optimal
 * SC: O(1)
 */

class KadanesAlgorithm {

    // Brute: compute sum of every subarray from scratch
    static int maxSumBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int best = arr[0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }
                if (sum > best) {
                    best = sum;
                }
            }
        }
        return best;
    }

    // Better: reuse running sum for each starting index
    static int maxSumBetter(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int best = arr[0];
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum > best) {
                    best = sum;
                }
            }
        }
        return best;
    }

    // Optimal: Kadane resets running sum whenever starting fresh is better
    static int maxSumOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int cur = arr[0];
        int best = arr[0];
        for (int i = 1; i < arr.length; i++) {
            cur = Math.max(arr[i], cur + arr[i]);
            if (cur > best) {
                best = cur;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSumBrute(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println(maxSumBetter(new int[]{1}));
        System.out.println(maxSumOptimal(new int[]{-3, -5, -2, -8}));
    }
}
