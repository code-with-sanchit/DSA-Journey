/**
 * Problem: Find the single missing number from range [1..N] given an array of size N - 1
 * Difficulty: Easy
 * Pattern: Math Formula / XOR
 * Approach: Check every value 1..N as brute, mark seen values in boolean array as better, or XOR as optimal.
 * TC: O(N^2) brute, O(N) better/optimal
 * SC: O(1) brute/optimal, O(N) better
 */

class FindMissingNumber {

    // Brute: linearly search for each integer from 1 to n
    static int missingBrute(int[] arr, int n) {
        if (arr == null || n <= 0) {
            return -1;
        }
        for (int num = 1; num <= n; num++) {
            boolean found = false;
            for (int val : arr) {
                if (val == num) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return num;
            }
        }
        return -1;
    }

    // Better: track seen numbers in a boolean array
    static int missingBetter(int[] arr, int n) {
        if (arr == null || n <= 0) {
            return -1;
        }
        boolean[] seen = new boolean[n + 1];
        for (int val : arr) {
            if (val >= 1 && val <= n) {
                seen[val] = true;
            }
        }
        for (int num = 1; num <= n; num++) {
            if (!seen[num]) {
                return num;
            }
        }
        return -1;
    }

    // Optimal: XOR avoids integer overflow of sum formula on large n
    static int missingOptimal(int[] arr, int n) {
        if (arr == null || n <= 0) {
            return -1;
        }
        int xor = 0;
        for (int i = 0; i < arr.length; i++) {
            xor ^= arr[i] ^ (i + 1);
        }
        xor ^= n;
        return xor;
    }

    public static void main(String[] args) {
        System.out.println(missingBrute(new int[]{1, 2, 4, 5}, 5));
        System.out.println(missingBetter(new int[]{1, 3}, 3));
        System.out.println(missingOptimal(new int[]{2, 3, 4, 5}, 5));
    }
}
