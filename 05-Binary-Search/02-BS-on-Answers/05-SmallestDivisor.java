/**
 * Problem: Find the smallest positive divisor such that sum of ceil(arr[i] / divisor) <= threshold
 * Difficulty: Medium
 * Pattern: Binary Search on Answer
 * Approach: Try divisors 1..max as brute, or binary search on divisor in [1..max].
 * TC: O(N * maxVal) brute, O(N log maxVal) optimal
 * SC: O(1)
 */

class SmallestDivisor {

    static long sumDiv(int[] arr, int div) {
        long sum = 0;
        for (int num : arr) {
            sum += (num + div - 1L) / div;
        }
        return sum;
    }

    static int maxVal(int[] arr) {
        int m = arr[0];
        for (int num : arr) if (num > m) m = num;
        return m;
    }

    // Brute: try every divisor from 1 up to max element
    static int smallestDivisorBrute(int[] arr, int threshold) {
        if (arr == null || arr.length == 0 || threshold < arr.length) {
            return -1;
        }
        int limit = maxVal(arr);
        for (int d = 1; d <= limit; d++) {
            if (sumDiv(arr, d) <= threshold) return d;
        }
        return -1;
    }
}
