/**
 * Problem: Check whether a non-negative integer is an Armstrong (narcissistic) number
 * Difficulty: Easy
 * Pattern: Digit Power Sum
 * Approach: Count digits, raise each digit to that power, and compare sum with original number.
 * TC: O(log10 N)
 * SC: O(1)
 */

class ArmstrongNumber {

    static boolean isArmstrong(int n) {
        if (n < 0) return false;
        int digits = (n == 0) ? 1 : (int) Math.floor(Math.log10(n)) + 1;
        int tmp = n, sum = 0;
        while (tmp > 0) {
            int d = tmp % 10;
            sum += (int) Math.pow(d, digits);
            tmp /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
        System.out.println(isArmstrong(9474));
        System.out.println(isArmstrong(123));
    }
}
