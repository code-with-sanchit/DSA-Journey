/**
 * Problem: Check if a number is an Armstrong number
 * Difficulty: Easy
 * Pattern: Digit Recursion / Math
 * Approach: Count digits, raise each digit to that power, and compare sum with original number.
 * TC: O(D) where D is digit count
 * SC: O(D) recursive, O(1) iterative
 */

class ArmstrongNumber {

    // Helper to count digits iteratively
    static int countDigits(int n) {
        if (n == 0) {
            return 1;
        }
        int count = 0;
        int temp = n;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    // Brute: convert digits with string length and loop
    static boolean isArmstrongLoop(int n) {
        if (n < 0) {
            return false;
        }
        int digits = countDigits(n);
        int temp = n;
        int sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            sum += (int) Math.pow(d, digits);
            temp /= 10;
        }
        return sum == n;
    }

    // Optimal: recursive sum of digit powers
    static int powerSumRecursive(int n, int digits) {
        if (n == 0) {
            return 0;
        }
        int d = n % 10;
        return (int) Math.pow(d, digits) + powerSumRecursive(n / 10, digits);
    }

    static boolean isArmstrongRecursive(int n) {
        if (n < 0) {
            return false;
        }
        int digits = countDigits(n);
        return powerSumRecursive(n, digits) == n;
    }

    public static void main(String[] args) {
        System.out.println("153 loop: " + isArmstrongLoop(153));
        System.out.println("370 rec: " + isArmstrongRecursive(370));
        System.out.println("123 rec: " + isArmstrongRecursive(123));
    }
}
