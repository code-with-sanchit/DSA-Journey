/**
 * Problem: Find the shortest contiguous substring of s that contains t as a subsequence
 * Difficulty: Hard
 * Pattern: Two-Pointer Forward/Backward Sweep
 * Approach: Match t forward inside s; once matched, walk backward from end to tighten the start index.
 * TC: O(|s| * |t|) worst case, fast in practice
 * SC: O(1)
 */

class MinimumWindowSubsequence {

    static String minWindowSubseq(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length()) return "";
        int n = s.length(), m = t.length();
        int bestStart = -1, bestLen = Integer.MAX_VALUE;
        int i = 0;
        while (i < n) {
            int j = 0;
            while (i < n && j < m) {
                if (s.charAt(i) == t.charAt(j)) j++;
                i++;
            }
            if (j < m) break;
            int end = i - 1;
            j = m - 1;
            while (j >= 0) {
                if (s.charAt(end) == t.charAt(j)) j--;
                end--;
            }
            int start = end + 1;
            if (i - start < bestLen) {
                bestLen = i - start;
                bestStart = start;
            }
            i = start + 1;
        }
        return (bestStart == -1) ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        System.out.println(minWindowSubseq("abcdebdde", "bde"));
        System.out.println(minWindowSubseq("jmeqksfrsdcmsiwvaovztaqenprpvnbstl", "u"));
    }
}
