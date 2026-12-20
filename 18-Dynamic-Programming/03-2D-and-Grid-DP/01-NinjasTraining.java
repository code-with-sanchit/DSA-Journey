/**
 * Problem: Maximize merit points over N days picking one of 3 activities with no consecutive repeats
 * Difficulty: Medium
 * Pattern: State-Compressed 2D DP
 * Approach: Keep 3-slot dp array for last activity chosen on previous day and transition across days.
 * TC: O(N)
 * SC: O(1)
 */

class NinjasTraining {

    static int maxPoints(int[][] points) {
        if (points == null || points.length == 0) return 0;
        int[] prev = {points[0][0], points[0][1], points[0][2]};
        for (int d = 1; d < points.length; d++) {
            int[] cur = new int[3];
            cur[0] = points[d][0] + Math.max(prev[1], prev[2]);
            cur[1] = points[d][1] + Math.max(prev[0], prev[2]);
            cur[2] = points[d][2] + Math.max(prev[0], prev[1]);
            prev = cur;
        }
        return Math.max(prev[0], Math.max(prev[1], prev[2]));
    }

    public static void main(String[] args) {
        System.out.println(maxPoints(new int[][]{{1, 2, 5}, {3, 1, 1}, {3, 3, 3}}));
        System.out.println(maxPoints(new int[][]{{10, 40, 70}, {20, 50, 80}, {30, 60, 90}}));
    }
}
