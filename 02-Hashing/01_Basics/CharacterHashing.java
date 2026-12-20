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
}
