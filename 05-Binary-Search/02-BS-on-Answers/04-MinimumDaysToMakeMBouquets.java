/**
 * Problem: Find the minimum day to make M bouquets each using K adjacent bloomed flowers
 * Difficulty: Medium
 * Pattern: Binary Search on Answer
 * Approach: Check every day from minDay to maxDay as brute, or binary search on [minDay..maxDay].
 * TC: O(N * range) brute, O(N log range) optimal
 * SC: O(1)
 */

class MinimumDaysToMakeMBouquets {

    static boolean canMake(int[] bloomDay, int day, int m, int k) {
        int bouquets = 0, run = 0;
        for (int b : bloomDay) {
            if (b <= day) {
                run++;
                if (run == k) {
                    bouquets++;
                    run = 0;
                }
            } else {
                run = 0;
            }
        }
        return bouquets >= m;
    }

    // Brute: try every day from min to max
    static int minDaysBrute(int[] bloomDay, int m, int k) {
        if (bloomDay == null || m <= 0 || k <= 0 || (long) m * k > bloomDay.length) {
            return -1;
        }
        int minD = bloomDay[0], maxD = bloomDay[0];
        for (int d : bloomDay) {
            minD = Math.min(minD, d);
            maxD = Math.max(maxD, d);
        }
        for (int d = minD; d <= maxD; d++) {
            if (canMake(bloomDay, d, m, k)) return d;
        }
        return -1;
    }

    // Optimal: binary search smallest day that yields at least m bouquets
    static int minDaysOptimal(int[] bloomDay, int m, int k) {
        if (bloomDay == null || m <= 0 || k <= 0 || (long) m * k > bloomDay.length) {
            return -1;
        }
        int low = bloomDay[0], high = bloomDay[0];
        for (int d : bloomDay) {
            low = Math.min(low, d);
            high = Math.max(high, d);
        }
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canMake(bloomDay, mid, m, k)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(minDaysBrute(new int[]{1, 10, 3, 10, 2}, 3, 1));
        System.out.println(minDaysOptimal(new int[]{1, 10, 3, 10, 2}, 3, 2));
        System.out.println(minDaysOptimal(new int[]{7, 7, 7, 7, 12, 7, 7}, 2, 3));
    }
}
