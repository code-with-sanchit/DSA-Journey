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

    // Optimal: build sequence in one pass using previous two numbers
    static List<Integer> sequenceOptimal(int n) {
        List<Integer> res = new ArrayList<>();
        if (n <= 0) {
            return res;
        }
        int prev2 = 0;
        int prev1 = 1;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                res.add(prev2);
            } else if (i == 1) {
                res.add(prev1);
            } else {
                int cur = prev1 + prev2;
                prev2 = prev1;
                prev1 = cur;
                res.add(cur);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(sequenceBrute(7));
        System.out.println(sequenceOptimal(10));
        System.out.println(sequenceOptimal(0));
    }
}
