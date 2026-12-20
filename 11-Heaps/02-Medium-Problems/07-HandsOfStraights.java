/**
 * Problem: Check if cards can be partitioned into groups of groupSize consecutive integers
 * Difficulty: Medium
 * Pattern: TreeMap Greedy
 * Approach: Count cards in a TreeMap and always start a group from the smallest remaining card.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.TreeMap;

class HandsOfStraights {

    // Optimal: greedily build consecutive groups from smallest available card
    static boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand == null || groupSize <= 0 || hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int card : hand) map.put(card, map.getOrDefault(card, 0) + 1);
        while (!map.isEmpty()) {
            int first = map.firstKey();
            for (int c = first; c < first + groupSize; c++) {
                Integer cnt = map.get(c);
                if (cnt == null) return false;
                if (cnt == 1) map.remove(c);
                else map.put(c, cnt - 1);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isNStraightHand(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3));
        System.out.println(isNStraightHand(new int[]{1, 2, 3, 4, 5}, 4));
        System.out.println(isNStraightHand(new int[]{1, 2, 3}, 1));
    }
}
