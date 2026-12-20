/**
 * Problem: Partition contiguous boards among K painters to minimize total time taken
 * Difficulty: Hard
 * Pattern: Binary Search on Answer
 * Approach: Check every time limit [maxBoard..sumBoards] as brute, or binary search using greedy painter counting.
 * TC: O(N * (sum - max)) brute, O(N log(sum - max)) optimal
 * SC: O(1)
 */

class PaintersPartition {

    static int paintersNeeded(int[] boards, long maxTime) {
        int painters = 1;
        long cur = 0;
        for (int b : boards) {
            if (cur + b > maxTime) {
                painters++;
                cur = b;
            } else {
                cur += b;
            }
        }
        return painters;
    }

    // Brute: try every candidate time limit
    static int minTimeBrute(int[] boards, int k) {
        if (boards == null || boards.length == 0 || k <= 0) {
            return -1;
        }
        long low = 0, high = 0;
        for (int b : boards) {
            low = Math.max(low, b);
            high += b;
        }
        for (long t = low; t <= high; t++) {
            if (paintersNeeded(boards, t) <= k) return (int) t;
        }
        return (int) high;
    }

    // Optimal: binary search minimum feasible max time per painter
    static int minTimeOptimal(int[] boards, int k) {
        if (boards == null || boards.length == 0 || k <= 0) {
            return -1;
        }
        long low = 0, high = 0;
        for (int b : boards) {
            low = Math.max(low, b);
            high += b;
        }
        long ans = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (paintersNeeded(boards, mid) <= k) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) ans;
    }

    public static void main(String[] args) {
        System.out.println(minTimeBrute(new int[]{10, 20, 30, 40}, 2));
        System.out.println(minTimeOptimal(new int[]{5, 5, 5, 5}, 2));
        System.out.println(minTimeOptimal(new int[]{1, 8, 11, 3}, 10));
    }
}
