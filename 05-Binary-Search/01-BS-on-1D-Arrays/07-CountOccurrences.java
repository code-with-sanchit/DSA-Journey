/**
 * Problem: Count total occurrences of target in a sorted array
 * Difficulty: Easy
 * Pattern: Binary Search (Bounds)
 * Approach: Count linearly as brute, or subtract lowerBound from upperBound in O(log N).
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class CountOccurrences {

    // Brute: linear count
    static int countBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int cnt = 0;
        for (int num : arr) {
            if (num == target) cnt++;
        }
        return cnt;
    }
}
