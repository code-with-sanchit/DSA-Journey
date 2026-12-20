/**
 * Problem: Find the single non-duplicate element in a sorted array where every other element appears twice
 * Difficulty: Medium
 * Pattern: Binary Search (Index Parity)
 * Approach: XOR scan as brute, or binary search using (even, odd) pair alignment before vs after the single item.
 * TC: O(N) brute, O(log N) optimal
 * SC: O(1)
 */

class SingleElementInSortedArray {

    // Brute: XOR all elements in one linear pass
    static int singleBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int xr = 0;
        for (int num : arr) {
            xr ^= num;
        }
        return xr;
    }
}
