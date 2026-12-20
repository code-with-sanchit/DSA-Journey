/**
 * Problem: Check if exact change can be given for every $5 lemonade purchase ($5, $10, $20 bills)
 * Difficulty: Easy
 * Pattern: Greedy Cash Tracking
 * Approach: Track counts of $5 and $10 bills; for $20 prefer giving $10+$5 before three $5 bills.
 * TC: O(N)
 * SC: O(1)
 */

class LemonadeChange {

    static boolean lemonadeChange(int[] bills) {
        if (bills == null) return true;
        int five = 0, ten = 0;
        for (int b : bills) {
            if (b == 5) {
                five++;
            } else if (b == 10) {
                if (five == 0) return false;
                five--;
                ten++;
            } else {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(lemonadeChange(new int[]{5, 5, 5, 10, 20}));
        System.out.println(lemonadeChange(new int[]{5, 5, 10, 10, 20}));
    }
}
