/**
 * Problem: Find the index of target in a sorted array (or -1 if missing)
 * Difficulty: Easy
 * Pattern: Binary Search
 * Approach: Linear scan as brute, recursive binary search as better, iterative binary search as optimal.
 * TC: O(N) brute, O(log N) better/optimal
 * SC: O(1) brute/optimal, O(log N) better
 */

class BinarySearch {

    // Brute: linear scan
    static int searchBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Better: recursive binary search
    static int searchRec(int[] arr, int low, int high, int target) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return searchRec(arr, mid + 1, high, target);
        return searchRec(arr, low, mid - 1, target);
    }

    static int searchBetter(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        return searchRec(arr, 0, arr.length - 1, target);
    }

    // Optimal: iterative binary search with O(1) space
    static int searchOptimal(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {-1, 0, 3, 5, 9, 12};
        System.out.println(searchBrute(a, 9));
        System.out.println(searchBetter(a, 2));
        System.out.println(searchOptimal(a, 12));
    }
}
