/**
 * Problem: Generate the first N terms of the Fibonacci sequence
 * Difficulty: Easy
 * Pattern: Recursion / Iteration
 * Approach: Call recursive fib per index, then build sequence iteratively in one pass.
 * TC: O(N * 2^N) brute, O(N) optimal
 * SC: O(N) for output list
 */

import java.util.ArrayList;
import java.util.List;

class FibonacciSequence {

    // Brute: compute every term independently using recursion
    static int fibTerm(int k) {
        if (k <= 1) {
            return k;
        }
        return fibTerm(k - 1) + fibTerm(k - 2);
    }

    static List<Integer> sequenceBrute(int n) {
        List<Integer> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        for (int i = 0; i < n; i++) {
            res.add(fibTerm(i));
        }
        return res;
    }
}
