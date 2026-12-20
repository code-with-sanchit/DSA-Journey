/**
 * Problem: Find the least ship weight capacity to ship all ordered packages within D days
 * Difficulty: Medium
 * Pattern: Binary Search on Answer
 * Approach: Check every capacity from max(weights) to sum(weights) as brute, or binary search that range.
 * TC: O(N * (sum - max)) brute, O(N log(sum - max)) optimal
 * SC: O(1)
 */

class CapacityToShipPackages {

    static int daysNeeded(int[] weights, int cap) {
        int days = 1, load = 0;
        for (int w : weights) {
            if (load + w > cap) {
                days++;
                load = w;
            } else {
                load += w;
            }
        }
        return days;
    }

    // Brute: try every capacity from max weight up to total sum
    static int shipBrute(int[] weights, int days) {
        if (weights == null || weights.length == 0 || days <= 0) {
            return -1;
        }
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        for (int cap = low; cap <= high; cap++) {
            if (daysNeeded(weights, cap) <= days) return cap;
        }
        return high;
    }

    // Optimal: binary search over [maxWeight..totalWeight]
    static int shipOptimal(int[] weights, int days) {
        if (weights == null || weights.length == 0 || days <= 0) {
            return -1;
        }
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (daysNeeded(weights, mid) <= days) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(shipBrute(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5));
        System.out.println(shipOptimal(new int[]{3, 2, 2, 4, 1, 4}, 3));
        System.out.println(shipOptimal(new int[]{1, 2, 3, 1, 1}, 4));
    }
}
