/**
 * Problem: Find the Kth missing positive integer from a strictly increasing positive array
 * Difficulty: Easy
 * Pattern: Binary Search on Missing Count
 * Approach: Increment k for every arr[i] <= k as brute, or binary search where missing count arr[mid]-(mid+1) >= k.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class KthMissingPositiveNumber {

    // Brute: each existing element <= k shifts the kth missing answer up by 1
    static int findKthBrute(int[] arr, int k) {
        if (k <= 0) {
            return -1;
        }
        if (arr == null || arr.length == 0) {
            return k;
        }
        for (int num : arr) {
            if (num <= k) k++;
            else break;
        }
        return k;
    }
}
