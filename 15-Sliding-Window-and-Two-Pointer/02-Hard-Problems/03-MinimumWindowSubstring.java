/**
 * Problem: Find minimum substring of s containing every character of t (with multiplicities)
 * Difficulty: Hard
 * Pattern: Shrinking Sliding Window + Frequency Counter
 * Approach: Track needed character counts; expand right until formed == t.length(), then shrink left greedily.
 * TC: O(|s| + |t|)
 * SC: O(1) fixed 256 array
 */

class MinimumWindowSubstring {

    static String minWindow(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length()) return "";
        int[] need = new int[256];
        for (int i = 0; i < t.length(); i++) need[t.charAt(i)]++;
        int left = 0, formed = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char rc = s.charAt(right);
            if (need[rc] > 0) formed++;
            need[rc]--;
            while (formed == t.length()) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char lc = s.charAt(left++);
                need[lc]++;
                if (need[lc] > 0) formed--;
            }
        }
        return (bestLen == Integer.MAX_VALUE) ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        System.out.println(minWindow("ADOBECODEBANC", "ABC"));
        System.out.println(minWindow("a", "a"));
        System.out.println(minWindow("a", "aa"));
    }
}
