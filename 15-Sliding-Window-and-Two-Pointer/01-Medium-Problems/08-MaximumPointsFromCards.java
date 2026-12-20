/**
 * Problem: Maximize score by picking exactly K cards from either the front or back of the array
 * Difficulty: Medium
 * Pattern: Fixed-Size Prefix/Suffix Window
 * Approach: Start taking all K from left, then trade leftmost chosen card for rightmost card K times.
 * TC: O(K)
 * SC: O(1)
 */

class MaximumPointsFromCards {

    static int maxScore(int[] cards, int k) {
        if (cards == null || cards.length == 0 || k <= 0) return 0;
        int n = cards.length;
        k = Math.min(k, n);
        int leftSum = 0;
        for (int i = 0; i < k; i++) leftSum += cards[i];
        int best = leftSum, rightSum = 0;
        for (int i = 0; i < k; i++) {
            leftSum -= cards[k - 1 - i];
            rightSum += cards[n - 1 - i];
            best = Math.max(best, leftSum + rightSum);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxScore(new int[]{1, 2, 3, 4, 5, 6, 1}, 3));
        System.out.println(maxScore(new int[]{2, 2, 2}, 2));
        System.out.println(maxScore(new int[]{9, 7, 7, 9, 7, 7, 9}, 7));
    }
}
