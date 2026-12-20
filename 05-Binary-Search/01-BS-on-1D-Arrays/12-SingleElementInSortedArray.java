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

    // Optimal: pairs sit at (even, odd) before single element and (odd, even) after
    static int singleOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int n = arr.length;
        if (n == 1) return arr[0];
        if (arr[0] != arr[1]) return arr[0];
        if (arr[n - 1] != arr[n - 2]) return arr[n - 1];
        int low = 1, high = n - 2;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                return arr[mid];
            }
            if ((mid % 2 == 1 && arr[mid] == arr[mid - 1])
                    || (mid % 2 == 0 && arr[mid] == arr[mid + 1])) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(singleBrute(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8}));
        System.out.println(singleOptimal(new int[]{3, 3, 7, 7, 10, 11, 11}));
        System.out.println(singleOptimal(new int[]{5}));
    }
}
