/**
 * Problem: Sort characters in a string in descending order of frequency
 * Difficulty: Medium
 * Pattern: Frequency Map + Bucket Sort
 * Approach: Sort entries with comparator as brute, or bucket by frequency count as optimal.
 * TC: O(N log K) brute, O(N) optimal
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class SortCharactersByFrequency {

    // Brute: count in HashMap and sort character keys by descending frequency
    static String sortBrute(String s) {
        if (s == null || s.isEmpty()) return "";
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) freq.put(c, freq.getOrDefault(c, 0) + 1);
        List<Character> chars = new ArrayList<>(freq.keySet());
        chars.sort((a, b) -> freq.get(b) - freq.get(a));
        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            int cnt = freq.get(c);
            for (int i = 0; i < cnt; i++) sb.append(c);
        }
        return sb.toString();
    }

    // Optimal: bucket characters by their exact frequency in O(N)
    static String sortOptimal(String s) {
        if (s == null || s.isEmpty()) return "";
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) freq.put(c, freq.getOrDefault(c, 0) + 1);
        List<List<Character>> buckets = new ArrayList<>();
        for (int i = 0; i <= s.length(); i++) buckets.add(new ArrayList<>());
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            buckets.get(e.getValue()).add(e.getKey());
        }
        StringBuilder sb = new StringBuilder();
        for (int f = s.length(); f >= 1; f--) {
            for (char c : buckets.get(f)) {
                for (int i = 0; i < f; i++) sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(sortBrute("tree"));
        System.out.println(sortOptimal("cccaaa"));
        System.out.println(sortOptimal("Aabb"));
    }
}
