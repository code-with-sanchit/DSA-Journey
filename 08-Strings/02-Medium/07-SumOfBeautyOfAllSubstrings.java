/**
 * Problem: Sum of (maxFreq - minFreq) over all substrings of a lowercase string
 * Difficulty: Medium
 * Pattern: Substring Frequency Scan
 * Approach: Maintain a 26-letter frequency array while extending each start index i to j.
 *           Only the frequency-updated O(26 * N^2) scan is practical here.
 * TC: O(26 * N^2)
 * SC: O(1)
 */

class SumOfBeautyOfAllSubstrings {

    // Optimal: update 26-char frequency array incrementally per start index
    static int beautySum(String s) {
        if (s == null || s.length() <= 1) return 0;
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];
            for (int j = i; j < s.length(); j++) {
                freq[s.charAt(j) - 'a']++;
                int maxF = 0, minF = Integer.MAX_VALUE;
                for (int f : freq) {
                    if (f > 0) {
                        if (f > maxF) maxF = f;
                        if (f < minF) minF = f;
                    }
                }
                total += (maxF - minF);
            }
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(beautySum("aabcb"));
        System.out.println(beautySum("aabcbaa"));
        System.out.println(beautySum("aaa"));
    }
}
