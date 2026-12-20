/**
 * Problem: Minimum energy for a frog to jump from stone 0 to n - 1 (steps of 1 or 2)
 * Difficulty: Easy
 * Pattern: 1D DP
 * Approach: At each stone take min cost from i - 1 or i - 2 using two rolling variables.
 * TC: O(N)
 * SC: O(1)
 */

class FrogJump {

    // Optimal O(1) space bottom-up DP
    static int minEnergy(int[] h) {
        if (h == null || h.length <= 1) return 0;
        int prev2 = 0, prev1 = Math.abs(h[1] - h[0]);
        for (int i = 2; i < h.length; i++) {
            int one = prev1 + Math.abs(h[i] - h[i - 1]);
            int two = prev2 + Math.abs(h[i] - h[i - 2]);
            int cur = Math.min(one, two);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(minEnergy(new int[]{10, 20, 30, 10}));
        System.out.println(minEnergy(new int[]{30, 10, 60, 10, 60, 50}));
    }
}
