/**
 * Problem: Check if any subsequence sums to K (non-negative integers)
 * Difficulty: Medium
 * Pattern: Recursion / Memoization / DP
 * Approach: Try take/skip recursively, cache states, or fill a 1D boolean DP array.
 * TC: O(2^N) brute, O(N * K) better/optimal
 * SC: O(N * K) better, O(K) optimal
 */

class CheckSubsequenceWithSumK {

    // Brute: recursive check with early pruning
    static boolean existsRec(int[] arr, int idx, int target) {
        if (target == 0) {
            return true;
        }
        if (idx == arr.length || target < 0) {
            return false;
        }
        if (existsRec(arr, idx + 1, target - arr[idx])) {
            return true;
        }
        return existsRec(arr, idx + 1, target);
    }

    static boolean checkBrute(int[] arr, int k) {
        if (arr == null || k < 0) {
            return false;
        }
        return existsRec(arr, 0, k);
    }

    // Better: memoized recursion (0 unknown, 1 false, 2 true)
    static boolean existsMemo(int[] arr, int idx, int target, byte[][] dp) {
        if (target == 0) {
            return true;
        }
        if (idx == arr.length || target < 0) {
            return false;
        }
        if (dp[idx][target] != 0) {
            return dp[idx][target] == 2;
        }
        boolean found = existsMemo(arr, idx + 1, target - arr[idx], dp)
                || existsMemo(arr, idx + 1, target, dp);
        dp[idx][target] = (byte) (found ? 2 : 1);
        return found;
    }

    static boolean checkBetter(int[] arr, int k) {
        if (arr == null || k < 0) {
            return false;
        }
        byte[][] dp = new byte[arr.length][k + 1];
        return existsMemo(arr, 0, k, dp);
    }

    // Optimal: 1D boolean subset sum DP
    static boolean checkOptimal(int[] arr, int k) {
        if (arr == null || k < 0) {
            return false;
        }
        boolean[] dp = new boolean[k + 1];
        dp[0] = true;
        for (int num : arr) {
            for (int t = k; t >= num; t--) {
                if (dp[t - num]) {
                    dp[t] = true;
                }
            }
        }
        return dp[k];
    }

    public static void main(String[] args) {
        int[] a = {4, 2, 5, 6, 7};
        System.out.println("brute 11: " + checkBrute(a, 11));
        System.out.println("better 3: " + checkBetter(a, 3));
        System.out.println("optimal 14: " + checkOptimal(a, 14));
    }
}
