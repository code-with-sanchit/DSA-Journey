/**
 * Problem: Return the largest-valued odd integer substring of a numeric string
 * Difficulty: Easy
 * Pattern: Right-to-Left Greedy Scan
 * Approach: The longest prefix ending at the rightmost odd digit is always the largest odd substring.
 *           Only one optimal scan exists.
 * TC: O(N)
 * SC: O(1) extra
 */

class LargestOddNumberInString {

    // Optimal: find rightmost odd digit and return prefix up to it
    static String largestOdd(String num) {
        if (num == null || num.isEmpty()) return "";
        for (int i = num.length() - 1; i >= 0; i--) {
            int digit = num.charAt(i) - '0';
            if ((digit & 1) == 1) {
                return num.substring(0, i + 1);
            }
        }
        return "";
    }

    public static void main(String[] args) {
        System.out.println(largestOdd("52"));
        System.out.println(largestOdd("4206"));
        System.out.println(largestOdd("35427"));
    }
}
