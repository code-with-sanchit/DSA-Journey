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
}
