/**
 * Problem: Count total digits in an integer N
 * Difficulty: Easy
 * Pattern: Math / Digit Loop
 * Approach: Divide by 10 in a loop as brute, or use floor(log10(|n|)) + 1 as optimal O(1).
 * TC: O(log10 N) brute, O(1) optimal
 * SC: O(1)
 */

class CountDigits {

    // Brute: divide by 10 until zero
    static int countBrute(int n) {
        if (n == 0) return 1;
        long x = Math.abs((long) n);
        int cnt = 0;
        while (x > 0) { cnt++; x /= 10; }
        return cnt;
    }
}
