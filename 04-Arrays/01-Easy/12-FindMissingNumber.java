/**
 * Problem: Find the single missing number from range [1..N] given an array of size N - 1
 * Difficulty: Easy
 * Pattern: Math Formula / XOR
 * Approach: Check every value 1..N as brute, mark seen values in boolean array as better, or XOR as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

class FindMissingNumber {

    // Brute: linearly search for each integer from 1 to n
    static int missingBrute(int[] arr, int n) {
        if (arr == null || n <= 0) {
            return -1;
        }
        for (int num = 1; num <= n; num++) {
            boolean found = false;
            for (int val : arr) {
                if (val == num) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return num;
            }
        }
        return -1;
    }
}
