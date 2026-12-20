/**
 * Problem: Determine whether an integer is a power of two
 * Difficulty: Easy
 * Pattern: Lowest Set Bit Trick
 * Approach: Divide by 2 in a loop as brute, or check n > 0 && (n & (n - 1)) == 0 as optimal.
 * TC: O(log N) brute, O(1) optimal
 * SC: O(1)
 */

class CheckIfPowerOfTwo {

    // Brute: divide by 2 while even
    static boolean isPow2Brute(int n) {
        if (n <= 0) return false;
        while (n % 2 == 0) n /= 2;
        return n == 1;
    }

    // Optimal: powers of two have exactly one set bit
    static boolean isPow2Optimal(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPow2Brute(16));
        System.out.println(isPow2Optimal(18));
        System.out.println(isPow2Optimal(0));
    }
}
