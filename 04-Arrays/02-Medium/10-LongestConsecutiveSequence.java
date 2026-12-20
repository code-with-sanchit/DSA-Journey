/**
 * Problem: Find the length of the longest consecutive integer sequence in an unsorted array
 * Difficulty: Medium
 * Pattern: HashSet
 * Approach: Probe x+1 by linear search as brute, sort and scan as better, or start counting only at sequence heads using HashSet.
 * TC: O(N^2) brute, O(N log N) better, O(N) optimal
 * SC: O(1) brute, O(N) better copy / optimal set
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class LongestConsecutiveSequence {

    // Brute: for each value linearly search for num + 1, num + 2, ...
    static boolean contains(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    static int longestBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int best = 1;
        for (int num : arr) {
            int cur = num;
            int len = 1;
            while (contains(arr, cur + 1)) {
                cur++;
                len++;
            }
            best = Math.max(best, len);
        }
        return best;
    }

    // Better: sort a copy and count adjacent consecutive steps
    static int longestBetter(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        int best = 1;
        int cur = 1;
        for (int i = 1; i < copy.length; i++) {
            if (copy[i] == copy[i - 1]) {
                continue;
            }
            if (copy[i] == copy[i - 1] + 1) {
                cur++;
            } else {
                cur = 1;
            }
            best = Math.max(best, cur);
        }
        return best;
    }

    // Optimal: HashSet starts counting only when num - 1 is absent
    static int longestOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        int best = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int cur = num;
                int len = 1;
                while (set.contains(cur + 1)) {
                    cur++;
                    len++;
                }
                best = Math.max(best, len);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestBrute(new int[]{100, 4, 200, 1, 3, 2}));
        System.out.println(longestBetter(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
        System.out.println(longestOptimal(new int[]{10, 5, 12, 3, 55, 30, 4, 11, 2}));
    }
}
