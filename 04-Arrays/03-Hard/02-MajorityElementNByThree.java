/**
 * Problem: Find all elements appearing strictly more than N/3 times
 * Difficulty: Medium
 * Pattern: Extended Boyer-Moore Voting
 * Approach: Nested count as brute, HashMap counts as better, two-candidate Boyer-Moore voting as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class MajorityElementNByThree {

    // Brute: count each distinct candidate with nested loops
    static List<Integer> majorityBrute(int[] arr) {
        List<Integer> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        int need = arr.length / 3;
        for (int i = 0; i < arr.length; i++) {
            if (res.contains(arr[i])) {
                continue;
            }
            int cnt = 0;
            for (int num : arr) {
                if (num == arr[i]) {
                    cnt++;
                }
            }
            if (cnt > need) {
                res.add(arr[i]);
            }
        }
        return res;
    }

    // Better: HashMap frequency count
    static List<Integer> majorityBetter(int[] arr) {
        List<Integer> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        Map<Integer, Integer> freq = new HashMap<>();
        int need = arr.length / 3;
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() > need) {
                res.add(e.getKey());
            }
        }
        return res;
    }
}
