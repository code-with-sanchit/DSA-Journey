/**
 * Problem: Determine if two strings are isomorphic (one-to-one character mapping)
 * Difficulty: Easy
 * Pattern: Bijection Mapping
 * Approach: Two HashMaps for s->t and t->s as brute, or two fixed 256 last-seen arrays as optimal.
 * TC: O(N)
 * SC: O(1) for fixed ASCII
 */

import java.util.HashMap;
import java.util.Map;

class IsomorphicStrings {

    // Brute: maintain two HashMaps enforcing bijection
    static boolean isIsomorphicMap(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) return false;
        Map<Character, Character> st = new HashMap<>();
        Map<Character, Character> ts = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (st.containsKey(a) && st.get(a) != b) return false;
            if (ts.containsKey(b) && ts.get(b) != a) return false;
            st.put(a, b);
            ts.put(b, a);
        }
        return true;
    }

    // Optimal: store last seen position + 1 in two fixed arrays
    static boolean isIsomorphicOptimal(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) return false;
        int[] m1 = new int[256];
        int[] m2 = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (m1[a] != m2[b]) return false;
            m1[a] = i + 1;
            m2[b] = i + 1;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isIsomorphicMap("egg", "add"));
        System.out.println(isIsomorphicOptimal("foo", "bar"));
        System.out.println(isIsomorphicOptimal("paper", "title"));
    }
}
