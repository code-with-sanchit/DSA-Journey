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

    // Optimal: binary search finds exact index where k missing numbers have passed
    static int findKthOptimal(int[] arr, int k) {
        if (k <= 0) {
            return -1;
        }
        if (arr == null || arr.length == 0) {
            return k;
        }
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int missing = arr[mid] - (mid + 1);
            if (missing < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low + k;
    }

    public static void main(String[] args) {
        System.out.println(findKthBrute(new int[]{2, 3, 4, 7, 11}, 5));
        System.out.println(findKthOptimal(new int[]{1, 2, 3, 4}, 2));
        System.out.println(findKthOptimal(new int[]{5, 6, 7}, 3));
    }
}
