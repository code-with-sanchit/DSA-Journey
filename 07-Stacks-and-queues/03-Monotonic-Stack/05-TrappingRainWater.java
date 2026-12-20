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

    // Better: precompute prefix and suffix maximum arrays
    static int trapBetter(int[] h) {
        if (h == null || h.length <= 2) return 0;
        int n = h.length;
        int[] left = new int[n], right = new int[n];
        left[0] = h[0];
        for (int i = 1; i < n; i++) left[i] = Math.max(left[i - 1], h[i]);
        right[n - 1] = h[n - 1];
        for (int i = n - 2; i >= 0; i--) right[i] = Math.max(right[i + 1], h[i]);
        int water = 0;
        for (int i = 0; i < n; i++) water += Math.min(left[i], right[i]) - h[i];
        return water;
    }

    // Optimal: two pointers advance whichever side has smaller height
    static int trapOptimal(int[] h) {
        if (h == null || h.length <= 2) return 0;
        int l = 0, r = h.length - 1, lMax = 0, rMax = 0, water = 0;
        while (l <= r) {
            if (h[l] <= h[r]) {
                if (h[l] >= lMax) lMax = h[l];
                else water += lMax - h[l];
                l++;
            } else {
                if (h[r] >= rMax) rMax = h[r];
                else water += rMax - h[r];
                r--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        System.out.println(trapBrute(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        System.out.println(trapBetter(new int[]{4, 2, 0, 3, 2, 5}));
        System.out.println(trapOptimal(new int[]{2, 2, 2}));
    }
}
