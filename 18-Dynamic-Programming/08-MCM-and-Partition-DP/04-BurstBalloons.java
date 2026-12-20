/**
 * Problem: Maximum coins obtained by bursting all balloons in optimal order
 * Difficulty: Hard
 * Pattern: Partition DP (Last Balloon Bursted)
 * Approach: Pad array with 1 on both ends and pick which balloon k bursts LAST inside [i..j].
 * TC: O(N^3)
 * SC: O(N^2)
 */

class BurstBalloons {

    static int maxCoins(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        int[][] dp = new int[n + 2][n + 2];
        for (int i = n; i >= 1; i--) {
            for (int j = i; j <= n; j++) {
                int best = 0;
                for (int k = i; k <= j; k++) {
                    int coins = a[i - 1] * a[k] * a[j + 1] + dp[i][k - 1] + dp[k + 1][j];
                    best = Math.max(best, coins);
                }
                dp[i][j] = best;
            }
        }
        return dp[1][n];
    }

    public static void main(String[] args) {
        System.out.println(maxCoins(new int[]{3, 1, 5, 8}));
        System.out.println(maxCoins(new int[]{1, 5}));
    }
}
