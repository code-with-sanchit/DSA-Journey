/**
 * Problem: Longest subarray containing at most 2 distinct fruit types
 * Difficulty: Medium
 * Pattern: Sliding Window + Frequency Map
 * Approach: Maintain a window frequency map shrinking left whenever distinct keys exceed 2.
 * TC: O(N)
 * SC: O(1) (at most 3 keys in map)
 */

import java.util.HashMap;
import java.util.Map;

class FruitIntoBaskets {

    static int totalFruit(int[] fruits) {
        if (fruits == null || fruits.length == 0) return 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < fruits.length; right++) {
            freq.put(fruits[right], freq.getOrDefault(fruits[right], 0) + 1);
            while (freq.size() > 2) {
                int lv = fruits[left++];
                int cnt = freq.get(lv) - 1;
                if (cnt == 0) freq.remove(lv);
                else freq.put(lv, cnt);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(totalFruit(new int[]{1, 2, 1}));
        System.out.println(totalFruit(new int[]{0, 1, 2, 2}));
        System.out.println(totalFruit(new int[]{1, 2, 3, 2, 2}));
    }
}
