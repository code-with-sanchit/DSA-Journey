/**
 * Problem: Compute total rainwater trapped between elevation bars
 * Difficulty: Hard
 * Pattern: Two Pointers / Prefix-Suffix Max
 * Approach: Find leftMax/rightMax per bar as brute, precompute prefix/suffix max arrays as better, two pointers as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

class TrappingRainWater {

    // Brute: compute left and right max for each index
    static int trapBrute(int[] h) {
        if (h == null || h.length <= 2) return 0;
        int n = h.length, water = 0;
        for (int i = 0; i < n; i++) {
            int lMax = 0, rMax = 0;
            for (int j = 0; j <= i; j++) lMax = Math.max(lMax, h[j]);
            for (int j = i; j < n; j++) rMax = Math.max(rMax, h[j]);
            water += Math.min(lMax, rMax) - h[i];
        }
        return water;
    }
}
