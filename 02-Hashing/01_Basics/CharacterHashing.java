/**
 * Problem: Count character frequencies in a string (ASCII letters)
 * Difficulty: Easy
 * Pattern: Fixed-Size Array Hashing
 * Approach: Count per query by scanning as brute, use a HashMap for general chars, or fixed 256-slot array for ASCII.
 * TC: O(N * Q) brute, O(N + Q) better/optimal
 * SC: O(N) better, O(1) optimal (fixed 256 array)
 */

import java.util.HashMap;
import java.util.Map;

class CharacterHashing {

    // Brute: scan the string for one character query
    static int countCharBrute(String s, char ch) {
        if (s == null) {
            return 0;
        }
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ch) {
                cnt++;
            }
        }
        return cnt;
    }

    // Better: HashMap works for any Unicode character
    static Map<Character, Integer> buildCharMap(String s) {
        Map<Character, Integer> map = new HashMap<>();
        if (s == null) {
            return map;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        return map;
    }

    // Optimal (ASCII): fixed 256 array gives direct O(1) lookup
    static int[] buildAsciiFreq(String s) {
        int[] freq = new int[256];
        if (s == null) {
            return freq;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 256) {
                freq[c]++;
            }
        }
        return freq;
    }

    public static void main(String[] args) {
        String s = "abracadabra";
        System.out.println("brute a: " + countCharBrute(s, 'a'));
        System.out.println("map r: " + buildCharMap(s).getOrDefault('r', 0));
        int[] ascii = buildAsciiFreq(s);
        System.out.println("ascii b: " + ascii['b']);
    }
}
