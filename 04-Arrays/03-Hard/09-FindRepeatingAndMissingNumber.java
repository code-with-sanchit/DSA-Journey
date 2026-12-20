/**
 * Problem: Find the repeating and missing numbers in an array of size N holding values from 1..N
 * Difficulty: Hard
 * Pattern: Math Equations / XOR
 * Approach: Nested count as brute, frequency array as better, sum and sum-of-squares math equations as optimal.
 *           Returns {repeating, missing}, or {-1, -1} for invalid input.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

import java.util.Arrays;

class FindRepeatingAndMissingNumber {

    // Brute: count occurrences of every value from 1 to n
    static int[] findBrute(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int n = arr.length;
        int rep = -1, mis = -1;
        for (int num = 1; num <= n; num++) {
            int cnt = 0;
            for (int val : arr) {
                if (val == num) cnt++;
            }
            if (cnt == 2) rep = num;
            else if (cnt == 0) mis = num;
        }
        return new int[]{rep, mis};
    }

    // Better: frequency array tracks count of each number in 1..n
    static int[] findBetter(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        int n = arr.length;
        int[] freq = new int[n + 1];
        for (int val : arr) {
            if (val >= 1 && val <= n) freq[val]++;
        }
        int rep = -1, mis = -1;
        for (int num = 1; num <= n; num++) {
            if (freq[num] == 2) rep = num;
            else if (freq[num] == 0) mis = num;
        }
        return new int[]{rep, mis};
    }

    // Optimal: solve R - M and R^2 - M^2 using long arithmetic
    static int[] findOptimal(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }
        long n = arr.length;
        long expectedSum = n * (n + 1) / 2;
        long expectedSq = n * (n + 1) * (2 * n + 1) / 6;
        long actualSum = 0, actualSq = 0;
        for (int val : arr) {
            actualSum += val;
            actualSq += (long) val * val;
        }
        long diff = actualSum - expectedSum;         // R - M
        long sqDiff = actualSq - expectedSq;         // R^2 - M^2
        if (diff == 0) {
            return new int[]{-1, -1};
        }
        long sum = sqDiff / diff;                    // R + M
        long rep = (diff + sum) / 2;
        long mis = rep - diff;
        return new int[]{(int) rep, (int) mis};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(findBrute(new int[]{3, 1, 2, 5, 3})));
        System.out.println(Arrays.toString(findBetter(new int[]{3, 1, 2, 5, 4, 6, 7, 5})));
        System.out.println(Arrays.toString(findOptimal(new int[]{4, 3, 6, 2, 1, 1})));
    }
}
