/**
 * Problem: Check whether string goal can be obtained by rotating string s
 * Difficulty: Easy
 * Pattern: Concatenation Substring Trick
 * Approach: Generate all N rotations and compare as brute, or check if (s + s) contains goal as optimal.
 * TC: O(N^2) brute, O(N) optimal average with contains
 * SC: O(N)
 */

class CheckStringRotation {

    // Brute: try every rotation shift
    static boolean isRotationBrute(String s, String goal) {
        if (s == null || goal == null || s.length() != goal.length()) return false;
        if (s.equals(goal)) return true;
        int n = s.length();
        for (int shift = 1; shift < n; shift++) {
            String rotated = s.substring(shift) + s.substring(0, shift);
            if (rotated.equals(goal)) return true;
        }
        return false;
    }

    // Optimal: every rotation of s is a substring of s + s
    static boolean isRotationOptimal(String s, String goal) {
        if (s == null || goal == null || s.length() != goal.length()) return false;
        return (s + s).contains(goal);
    }

    public static void main(String[] args) {
        System.out.println(isRotationBrute("abcde", "cdeab"));
        System.out.println(isRotationOptimal("abcde", "abced"));
        System.out.println(isRotationOptimal("", ""));
    }
}
