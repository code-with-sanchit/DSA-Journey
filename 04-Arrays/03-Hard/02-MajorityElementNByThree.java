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

    // Optimal: at most two elements can appear more than n/3 times
    static List<Integer> majorityOptimal(int[] arr) {
        List<Integer> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        int c1 = 0, c2 = 0, cnt1 = 0, cnt2 = 0;
        for (int num : arr) {
            if (cnt1 == 0 && (cnt2 == 0 || num != c2)) {
                c1 = num;
                cnt1 = 1;
            } else if (cnt2 == 0 && num != c1) {
                c2 = num;
                cnt2 = 1;
            } else if (num == c1) {
                cnt1++;
            } else if (num == c2) {
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }
        int f1 = 0, f2 = 0;
        for (int num : arr) {
            if (num == c1) f1++;
            else if (num == c2) f2++;
        }
        int need = arr.length / 3;
        if (f1 > need) res.add(c1);
        if (c2 != c1 && f2 > need) res.add(c2);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(majorityBrute(new int[]{3, 2, 3}));
        System.out.println(majorityBetter(new int[]{1, 2}));
        System.out.println(majorityOptimal(new int[]{1, 1, 1, 3, 3, 2, 2, 2}));
    }
}
