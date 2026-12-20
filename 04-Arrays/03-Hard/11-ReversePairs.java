/**
 * Problem: Count pairs (i, j) where i < j and arr[i] > 2 * arr[j]
 * Difficulty: Hard
 * Pattern: Merge Sort + Two Pointer Count
 * Approach: Check every pair with long math as brute, or count reverse pairs before merging each sorted half pair.
 * TC: O(N^2) brute, O(N log N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.Arrays;

class ReversePairs {

    // Brute: check all pairs using long to avoid 2 * arr[j] overflow
    static int reversePairsBrute(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if ((long) arr[i] > 2L * arr[j]) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    // Optimal: count cross pairs in O(high-low) before standard merge
    static int countCross(int[] arr, int low, int mid, int high) {
        int cnt = 0;
        int right = mid + 1;
        for (int left = low; left <= mid; left++) {
            while (right <= high && (long) arr[left] > 2L * arr[right]) {
                right++;
            }
            cnt += (right - (mid + 1));
        }
        return cnt;
    }

    static void merge(int[] arr, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;
        while (i <= mid && j <= high) {
            temp[k++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= high) temp[k++] = arr[j++];
        System.arraycopy(temp, 0, arr, low, temp.length);
    }

    static int mergeSortCount(int[] arr, int low, int high) {
        if (low >= high) {
            return 0;
        }
        int mid = low + (high - low) / 2;
        int cnt = mergeSortCount(arr, low, mid);
        cnt += mergeSortCount(arr, mid + 1, high);
        cnt += countCross(arr, low, mid, high);
        merge(arr, low, mid, high);
        return cnt;
    }

    static int reversePairsOptimal(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        int[] copy = Arrays.copyOf(arr, arr.length);
        return mergeSortCount(copy, 0, copy.length - 1);
    }

    public static void main(String[] args) {
        System.out.println(reversePairsBrute(new int[]{1, 3, 2, 3, 1}));
        System.out.println(reversePairsOptimal(new int[]{2, 4, 3, 5, 1}));
        System.out.println(reversePairsOptimal(new int[]{40, 25, 19, 12, 9, 6, 2}));
    }
}
