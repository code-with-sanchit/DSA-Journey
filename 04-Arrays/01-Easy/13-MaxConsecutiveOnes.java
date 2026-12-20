/**
 * Problem: Find the maximum number of consecutive 1s in a binary array
 * Difficulty: Easy
 * Pattern: Single Pass Counter
 * Approach: Scan once maintaining current streak of 1s and best streak seen so far.
 *           Only a single pass is needed; no better or slower real variation exists.
 * TC: O(N)
 * SC: O(1)
 */

class MaxConsecutiveOnes {

    // Optimal: reset streak on 0 and track max on 1
    static int findMaxConsecutiveOnes(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int cur = 0;
        int best = 0;
        for (int num : arr) {
            if (num == 1) {
                cur++;
                if (cur > best) {
                    best = cur;
                }
            } else {
                cur = 0;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(findMaxConsecutiveOnes(new int[]{1, 1, 0, 1, 1, 1}));
        System.out.println(findMaxConsecutiveOnes(new int[]{0, 0, 0}));
        System.out.println(findMaxConsecutiveOnes(new int[]{1, 1, 1, 1}));
    }
}
