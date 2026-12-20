/**
 * Problem: Return all positive divisors of N in ascending order
 * Difficulty: Easy
 * Pattern: Sqrt Divisor Pairing
 * Approach: Loop 1..N as brute, or loop 1..sqrt(N) collecting paired divisors i and n/i as optimal.
 * TC: O(N) brute, O(sqrt(N) log sqrt(N)) optimal
 * SC: O(number of divisors)
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class PrintAllDivisors {

    // Brute: check every number from 1 to n
    static List<Integer> divisorsBrute(int n) {
        List<Integer> res = new ArrayList<>();
        if (n <= 0) return res;
        for (int i = 1; i <= n; i++) if (n % i == 0) res.add(i);
        return res;
    }

    // Optimal: iterate up to sqrt(n) adding both i and n/i
    static List<Integer> divisorsOptimal(int n) {
        List<Integer> res = new ArrayList<>();
        if (n <= 0) return res;
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                res.add(i);
                if (i != n / i) res.add(n / i);
            }
        }
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(divisorsBrute(12));
        System.out.println(divisorsOptimal(36));
        System.out.println(divisorsOptimal(13));
    }
}
