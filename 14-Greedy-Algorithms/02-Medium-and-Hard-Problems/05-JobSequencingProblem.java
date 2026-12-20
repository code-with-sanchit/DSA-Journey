/**
 * Problem: Schedule unit-time jobs before their deadlines to maximize total profit
 * Difficulty: Medium
 * Pattern: Greedy Deadline Slot Placement
 * Approach: Sort jobs by descending profit and place each in the latest free slot <= its deadline.
 * TC: O(N log N + N * maxDeadline)
 * SC: O(maxDeadline)
 */

import java.util.Arrays;

class JobSequencingProblem {

    static int[] jobScheduling(int[][] jobs) {
        if (jobs == null || jobs.length == 0) return new int[]{0, 0};
        int[][] copy = new int[jobs.length][2];
        int maxD = 0;
        for (int i = 0; i < jobs.length; i++) {
            copy[i] = new int[]{jobs[i][0], jobs[i][1]}; // {deadline, profit}
            maxD = Math.max(maxD, jobs[i][0]);
        }
        Arrays.sort(copy, (a, b) -> b[1] - a[1]);
        boolean[] used = new boolean[maxD + 1];
        int count = 0, profit = 0;
        for (int[] job : copy) {
            for (int t = job[0]; t >= 1; t--) {
                if (!used[t]) {
                    used[t] = true;
                    count++;
                    profit += job[1];
                    break;
                }
            }
        }
        return new int[]{count, profit};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(jobScheduling(new int[][]{{4,20},{1,10},{1,40},{1,30}})));
        System.out.println(Arrays.toString(jobScheduling(new int[][]{{2,100},{1,19},{2,27},{1,25},{3,15}})));
    }
}
