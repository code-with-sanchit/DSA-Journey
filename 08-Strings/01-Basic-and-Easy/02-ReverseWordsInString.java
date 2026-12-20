/**
 * Problem: Reverse the order of words in a string, trimming extra spaces
 * Difficulty: Medium
 * Pattern: String Scanning
 * Approach: Split by regex whitespace as brute, or scan backward building words directly in one pass.
 * TC: O(N)
 * SC: O(N)
 */

class ReverseWordsInString {

    // Brute: trim, split on whitespace, and append in reverse order
    static String reverseBrute(String s) {
        if (s == null) return "";
        String trimmed = s.trim();
        if (trimmed.isEmpty()) return "";
        String[] parts = trimmed.split("\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = parts.length - 1; i >= 0; i--) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(parts[i]);
        }
        return sb.toString();
    }

    // Optimal: scan from right skipping extra spaces without regex allocation
    static String reverseOptimal(String s) {
        if (s == null || s.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') i--;
            if (i < 0) break;
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') i--;
            if (sb.length() > 0) sb.append(' ');
            sb.append(s, i + 1, end + 1);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseBrute("the sky is blue"));
        System.out.println(reverseOptimal("  hello   world  "));
        System.out.println(reverseOptimal("a good   example"));
    }
}
