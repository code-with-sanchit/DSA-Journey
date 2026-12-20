/**
 * Problem: Count substrings containing at least one 'a', one 'b', and one 'c'
 * Difficulty: Medium
 * Pattern: Last Seen Index Tracking
 * Approach: At each index i, every start index from 0 up to min(lastA, lastB, lastC) forms a valid substring.
 * TC: O(N)
 * SC: O(1)
 */

class SubstringsContainingAllThreeCharacters {

    static int numberOfSubstrings(String s) {
        if (s == null || s.length() < 3) return 0;
        int[] last = {-1, -1, -1};
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (idx >= 0 && idx < 3) last[idx] = i;
            int minLast = Math.min(last[0], Math.min(last[1], last[2]));
            if (minLast != -1) count += (minLast + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numberOfSubstrings("abcabc"));
        System.out.println(numberOfSubstrings("aaacb"));
        System.out.println(numberOfSubstrings("abc"));
    }
}
