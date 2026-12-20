/**
 * Problem: Minimum energy for frog to reach n - 1 jumping between 1 and K stones at a time
 * Difficulty: Medium
 * Pattern: 1D DP (Bounded Transition)
 * Approach: For each stone i, check all previous stones j in [max(0, i-k)..i-1].
 * TC: O(N * K)
 * SC: O(N)
 */

class FrogJumpWithKDistances {

    static int minEnergyK(int[] h, int k) {
        if (h == null || h.length <= 1 || k <= 0) return 0;
        int n = h.length;
        int[] dp = new int[n];
        for (int i = 1; i < n; i++) {
            int best = Integer.MAX_VALUE;
            for (int step = 1; step <= k && i - step >= 0; step++) {
                best = Math.min(best, dp[i - step] + Math.abs(h[i] - h[i - step]));
            }
            dp[i] = best;
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(minEnergyK(new int[]{10, 30, 40, 50, 20}, 3));
        System.out.println(minEnergyK(new int[]{10, 20, 10}, 1));
    }
}
