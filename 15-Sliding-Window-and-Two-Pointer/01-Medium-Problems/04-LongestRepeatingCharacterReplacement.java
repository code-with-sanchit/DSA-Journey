/**
 * Problem: Longest substring obtainable with same uppercase letter after at most K replacements
 * Difficulty: Medium
 * Pattern: Sliding Window + Max Frequency
 * Approach: Expand right updating maxFreq; shrink left by 1 whenever windowLen - maxFreq > K.
 * TC: O(N)
 * SC: O(1)
 */

class LongestRepeatingCharacterReplacement {

    static int characterReplacement(String s, int k) {
        if (s == null || s.isEmpty()) return 0;
        int[] freq = new int[26];
        int left = 0, maxFreq = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            int f = ++freq[s.charAt(right) - 'A'];
            if (f > maxFreq) maxFreq = f;
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left++) - 'A']--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(characterReplacement("ABAB", 2));
        System.out.println(characterReplacement("AABABBA", 1));
    }
}
