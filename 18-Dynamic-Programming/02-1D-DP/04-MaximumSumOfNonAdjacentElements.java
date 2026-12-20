/**
 * Problem: Maximize sum of subsequence with no two adjacent elements chosen
 * Difficulty: Medium
 * Pattern: Pick / Skip 1D DP
 * Approach: Maintain best answer at i - 1 and i - 2; choose max(take, skip).
 * TC: O(N)
 * SC: O(1)
 */

class MaximumSumOfNonAdjacentElements {

    static int maxNonAdjacentSum(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int prev2 = 0, prev1 = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int cur = Math.max(arr[i] + prev2, prev1);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(maxNonAdjacentSum(new int[]{2, 1, 4, 9}));
        System.out.println(maxNonAdjacentSum(new int[]{1, 2, 3, 1, 3, 5, 8, 1, 9}));
    }
}
