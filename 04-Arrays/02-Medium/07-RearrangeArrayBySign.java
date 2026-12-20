/**
 * Problem: Rearrange array elements so positives and negatives alternate starting with positive
 * Difficulty: Medium
 * Pattern: Two-Index Placement
 * Approach: Split into two lists then interleave as brute, or place directly at even/odd indices in one pass.
 *           (Fallback handles unequal counts cleanly.)
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class RearrangeArrayBySign {

    // Brute: collect positives and negatives separately, then interleave
    static int[] rearrangeBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        for (int num : arr) {
            if (num >= 0) pos.add(num);
            else neg.add(num);
        }
        int[] res = new int[arr.length];
        int i = 0, p = 0, n = 0;
        while (p < pos.size() && n < neg.size()) {
            res[i++] = pos.get(p++);
            res[i++] = neg.get(n++);
        }
        while (p < pos.size()) res[i++] = pos.get(p++);
        while (n < neg.size()) res[i++] = neg.get(n++);
        return res;
    }

    // Optimal (equal counts): fill even indices with positives and odd with negatives in one pass
    static int[] rearrangeOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int posCount = 0;
        for (int num : arr) {
            if (num >= 0) posCount++;
        }
        if (posCount * 2 != arr.length) {
            return rearrangeBrute(arr);
        }
        int[] res = new int[arr.length];
        int posIdx = 0;
        int negIdx = 1;
        for (int num : arr) {
            if (num >= 0) {
                res[posIdx] = num;
                posIdx += 2;
            } else {
                res[negIdx] = num;
                negIdx += 2;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(rearrangeBrute(new int[]{3, 1, -2, -5, 2, -4})));
        System.out.println(Arrays.toString(rearrangeOptimal(new int[]{-1, 1})));
        System.out.println(Arrays.toString(rearrangeOptimal(new int[]{1, 2, -4, -5, 3, 4})));
    }
}
