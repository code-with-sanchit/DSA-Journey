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
}
