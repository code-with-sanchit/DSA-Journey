/**
 * Problem: Search if target exists in a rotated sorted array that may contain duplicates
 * Difficulty: Medium
 * Pattern: Binary Search with Duplicate Shrinking
 * Approach: Linear scan as brute, or shrink low/high when arr[low] == arr[mid] == arr[high].
 * TC: O(N) worst case, O(log N) average
 * SC: O(1)
 */

class SearchInRotatedSortedArrayII {

    // Brute: linear scan
    static boolean searchBrute(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        for (int num : arr) {
            if (num == target) return true;
        }
        return false;
    }

    // Optimal: shrink ambiguous equal ends before checking sorted half
    static boolean searchOptimal(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return true;
            }
            if (arr[low] == arr[mid] && arr[mid] == arr[high]) {
                low++;
                high--;
                continue;
            }
            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {2, 5, 6, 0, 0, 1, 2};
        System.out.println(searchBrute(a, 0));
        System.out.println(searchOptimal(a, 3));
        System.out.println(searchOptimal(new int[]{3, 1, 2, 3, 3, 3, 3}, 1));
    }
}
