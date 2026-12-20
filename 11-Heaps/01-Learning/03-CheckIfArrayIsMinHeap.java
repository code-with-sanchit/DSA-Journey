/**
 * Problem: Check whether an array represents a valid binary min-heap
 * Difficulty: Easy
 * Pattern: Heap Property Check
 * Approach: For every internal node i in [0..(n/2)-1], verify arr[i] <= children.
 * TC: O(N)
 * SC: O(1)
 */

class CheckIfArrayIsMinHeap {

    // Optimal: check only internal nodes up to n/2 - 1
    static boolean isMinHeap(int[] arr) {
        if (arr == null || arr.length <= 1) return true;
        int n = arr.length;
        for (int i = 0; i <= (n - 2) / 2; i++) {
            int l = 2 * i + 1;
            int r = 2 * i + 2;
            if (l < n && arr[i] > arr[l]) return false;
            if (r < n && arr[i] > arr[r]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isMinHeap(new int[]{10, 15, 30, 40, 50, 100, 40}));
        System.out.println(isMinHeap(new int[]{10, 30, 20, 15}));
        System.out.println(isMinHeap(new int[]{5}));
    }
}
