/**
 * Problem: Count pairs (i, j) such that i < j and arr[i] > arr[j]
 * Difficulty: Hard
 * Pattern: Merge Sort Divide and Conquer
 * Approach: Check every pair as brute, or count inversions while merging two sorted halves.
 * TC: O(N^2) brute, O(N log N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Arrays;

class CountInversions {

    // Brute: double loop comparing every pair
    static long countBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        long cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    // Optimal: merge sort adds (mid - left + 1) whenever right element is smaller
    static long mergeAndCount(int[] arr, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;
        long inv = 0;
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                inv += (mid - i + 1);
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= high) temp[k++] = arr[j++];
        System.arraycopy(temp, 0, arr, low, temp.length);
        return inv;
    }

    static long mergeSortCount(int[] arr, int low, int high) {
        if (low >= high) {
            return 0;
        }
        int mid = low + (high - low) / 2;
        long cnt = mergeSortCount(arr, low, mid);
        cnt += mergeSortCount(arr, mid + 1, high);
        cnt += mergeAndCount(arr, low, mid, high);
        return cnt;
    }

    static long countOptimal(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        int[] copy = Arrays.copyOf(arr, arr.length);
        return mergeSortCount(copy, 0, copy.length - 1);
    }

    public static void main(String[] args) {
        System.out.println(countBrute(new int[]{5, 4, 3, 2, 1}));
        System.out.println(countOptimal(new int[]{5, 3, 2, 1, 4}));
        System.out.println(countOptimal(new int[]{1, 2, 3, 4}));
    }
}
