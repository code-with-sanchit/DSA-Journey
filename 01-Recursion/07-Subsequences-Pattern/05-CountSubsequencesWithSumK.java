/**
 * Problem: Count subsequences whose elements sum to K (non-negative integers)
 * Difficulty: Medium
 * Pattern: Recursion / Memoization / DP
 * Approach: Explore take/skip recursively, cache (idx, sum) states, then tabulate bottom-up.
 * TC: O(2^N) brute, O(N * K) better/optimal
 * SC: O(N * K) better, O(K) optimal
 */

import java.util.Arrays;

class CountSubsequencesWithSumK {

    // Brute: pick/not-pick recursion
    static int rec(int[] arr, int idx, int sum, int k) {
        if (sum > k) {
            return 0;
        }
        if (idx == arr.length) {
            return (sum == k) ? 1 : 0;
        }
        return rec(arr, idx + 1, sum + arr[idx], k) + rec(arr, idx + 1, sum, k);
    }

    static int countBrute(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            return 0;
        }
        return rec(arr, 0, 0, k);
    }

    // Better: top-down memoization
    static int memo(int[] arr, int idx, int target, int[][] dp) {
        if (idx == arr.length) {
            return (target == 0) ? 1 : 0;
        }
        if (dp[idx][target] != -1) {
            return dp[idx][target];
        }
        int skip = memo(arr, idx + 1, target, dp);
        int take = (arr[idx] <= target) ? memo(arr, idx + 1, target - arr[idx], dp) : 0;
        dp[idx][target] = skip + take;
        return dp[idx][target];
    }

    static int countBetter(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            return 0;
        }
        int[][] dp = new int[arr.length][k + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return memo(arr, 0, k, dp);
    }

    // Optimal: 1D bottom-up DP array
    static int countOptimal(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            return 0;
        }
        int[] dp = new int[k + 1];
        dp[0] = 1;
        for (int num : arr) {
            for (int t = k; t >= num; t--) {
                dp[t] += dp[t - num];
            }
        }
        return dp[k];
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 3};
        System.out.println("brute: " + countBrute(a, 6));
        System.out.println("better: " + countBetter(a, 6));
        System.out.println("optimal: " + countOptimal(new int[]{0, 0, 1}, 1));
    }
}
