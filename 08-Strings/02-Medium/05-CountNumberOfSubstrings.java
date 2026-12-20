/**
 * Problem: Count substrings with exactly K distinct characters
 * Difficulty: Medium
 * Pattern: Sliding Window (At Most K)
 * Approach: Nested frequency count as brute, or atMost(k) - atMost(k - 1) sliding window as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) fixed 26 array
 */

class CountNumberOfSubstrings {

    // Brute: check every substring tracking distinct letter count
    static int countBrute(String s, int k) {
        if (s == null || s.isEmpty() || k <= 0) return 0;
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];
            int distinct = 0;
            for (int j = i; j < s.length(); j++) {
                int idx = s.charAt(j) - 'a';
                if (freq[idx]++ == 0) distinct++;
                if (distinct == k) ans++;
                else if (distinct > k) break;
            }
        }
        return ans;
    }
}
