/**
 * Problem: Find the minimum integer eating speed so all banana piles are finished within H hours
 * Difficulty: Medium
 * Pattern: Binary Search on Answer
 * Approach: Try speeds 1..max(piles) as brute, or binary search on speed checking feasibility in O(N).
 * TC: O(N * maxPile) brute, O(N log maxPile) optimal
 * SC: O(1)
 */

class KokoEatingBananas {

    static long hoursNeeded(int[] piles, int speed) {
        long hours = 0;
        for (int p : piles) {
            hours += (p + speed - 1L) / speed;
        }
        return hours;
    }

    static int maxVal(int[] piles) {
        int m = piles[0];
        for (int p : piles) if (p > m) m = p;
        return m;
    }

    // Brute: try every integer speed from 1 to max pile
    static int minSpeedBrute(int[] piles, int h) {
        if (piles == null || piles.length == 0 || h < piles.length) {
            return -1;
        }
        int limit = maxVal(piles);
        for (int s = 1; s <= limit; s++) {
            if (hoursNeeded(piles, s) <= h) {
                return s;
            }
        }
        return -1;
    }

    // Optimal: binary search smallest feasible speed in [1..maxPile]
    static int minSpeedOptimal(int[] piles, int h) {
        if (piles == null || piles.length == 0 || h < piles.length) {
            return -1;
        }
        int low = 1, high = maxVal(piles), ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (hoursNeeded(piles, mid) <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(minSpeedBrute(new int[]{3, 6, 7, 11}, 8));
        System.out.println(minSpeedOptimal(new int[]{30, 11, 23, 4, 20}, 5));
        System.out.println(minSpeedOptimal(new int[]{30, 11, 23, 4, 20}, 6));
    }
}
