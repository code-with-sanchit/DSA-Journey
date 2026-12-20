/**
 * Problem: Return all divisors of N sorted without calling sort
 * Difficulty: Easy
 * Pattern: Two-List Sqrt Pairing
 * Approach: Collect small divisors ascending and large paired divisors ascending then append large list reversed.
 * TC: O(sqrt(N))
 * SC: O(divisors)
 */

import java.util.ArrayList;
import java.util.List;

class DivisorsOfANumber {

    static List<Integer> allDivisors(int n) {
        List<Integer> small = new ArrayList<>(), large = new ArrayList<>();
        if (n <= 0) return small;
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                small.add(i);
                if (i != n / i) large.add(n / i);
            }
        }
        for (int i = large.size() - 1; i >= 0; i--) small.add(large.get(i));
        return small;
    }

    public static void main(String[] args) {
        System.out.println(allDivisors(36));
        System.out.println(allDivisors(28));
        System.out.println(allDivisors(1));
    }
}
