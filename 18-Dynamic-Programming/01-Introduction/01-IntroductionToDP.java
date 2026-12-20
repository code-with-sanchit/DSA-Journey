/**
 * Problem: Demonstrate recursion -> memoization -> tabulation -> space optimization on Fibonacci
 * Difficulty: Easy
 * Pattern: DP Progression
 * Approach: Compute nth Fibonacci number progressing from O(2^N) recursion down to O(N) time, O(1) space.
 * TC: O(2^N) brute, O(N) better/optimal
 * SC: O(N) brute/better, O(1) optimal
 */

import java.util.Arrays;

class IntroductionToDP {

    // Brute: plain recursion
    static int fibRec(int n) {
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }
}
