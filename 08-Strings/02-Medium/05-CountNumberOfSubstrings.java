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

    // Optimal: exactly(k) = atMost(k) - atMost(k - 1)
    static int atMost(String s, int k) {
        if (k <= 0) return 0;
        int[] freq = new int[26];
        int left = 0, distinct = 0, total = 0;
        for (int right = 0; right < s.length(); right++) {
            if (freq[s.charAt(right) - 'a']++ == 0) distinct++;
            while (distinct > k) {
                if (--freq[s.charAt(left++) - 'a'] == 0) distinct--;
            }
            total += (right - left + 1);
        }
        return total;
    }

    static int countOptimal(String s, int k) {
        if (s == null || s.isEmpty() || k <= 0) return 0;
        return atMost(s, k) - atMost(s, k - 1);
    }

    public static void main(String[] args) {
        System.out.println(countBrute("aba", 2));
        System.out.println(countOptimal("abaaca", 1));
        System.out.println(countOptimal("abcbaa", 3));
    }
}
