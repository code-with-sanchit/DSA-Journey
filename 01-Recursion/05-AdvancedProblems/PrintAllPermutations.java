/**
 * Problem: Generate all permutations of an array of distinct integers
 * Difficulty: Medium
 * Pattern: Backtracking
 * Approach: First use a visited array to build each permutation, then swap in place to avoid extra tracking space.
 * TC: O(N! * N)
 * SC: O(N) extra for visited array, O(1) extra for swapping (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class PrintAllPermutations {

    // Brute: track used indices with a boolean array
    static void permVisitedHelper(int[] arr, boolean[] used, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == arr.length) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {
                used[i] = true;
                cur.add(arr[i]);
                permVisitedHelper(arr, used, cur, res);
                cur.remove(cur.size() - 1);
                used[i] = false;
            }
        }
    }

    static List<List<Integer>> permutationsWithVisited(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        permVisitedHelper(arr, new boolean[arr.length], new ArrayList<>(), res);
        return res;
    }

    // Optimal: swap elements in place during backtracking
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void permSwapHelper(int[] arr, int idx, List<List<Integer>> res) {
        if (idx == arr.length) {
            List<Integer> cur = new ArrayList<>();
            for (int num : arr) {
                cur.add(num);
            }
            res.add(cur);
            return;
        }
        for (int i = idx; i < arr.length; i++) {
            swap(arr, idx, i);
            permSwapHelper(arr, idx + 1, res);
            swap(arr, idx, i);
        }
    }

    static List<List<Integer>> permutationsOptimal(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        permSwapHelper(arr, 0, res);
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println("visited: " + permutationsWithVisited(arr));
        System.out.println("swap: " + permutationsOptimal(arr));
        System.out.println("empty: " + permutationsOptimal(new int[0]));
    }
}
