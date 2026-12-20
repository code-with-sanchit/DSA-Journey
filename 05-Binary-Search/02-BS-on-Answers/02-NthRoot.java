/**
 * Problem: Find the exact integer Nth root of M (or -1 if not a perfect Nth power)
 * Difficulty: Easy
 * Pattern: Binary Search on Answer
 * Approach: Check each integer from 1 to M as brute, or binary search using overflow-safe power comparison.
 * TC: O(M * N) brute, O(N log M) optimal
 * SC: O(1)
 */

class NthRoot {

    // Helper returning -1 if mid^n < m, 0 if equal, 1 if greater
    static int comparePow(int mid, int n, int m) {
        long val = 1;
        for (int i = 0; i < n; i++) {
            val *= mid;
            if (val > m) return 1;
        }
        return (val == m) ? 0 : -1;
    }

    // Brute: linear search from 1 to m
    static int nthRootBrute(int n, int m) {
        if (n <= 0 || m < 0) {
            return -1;
        }
        if (m == 0) return 0;
        for (int i = 1; i <= m; i++) {
            int cmp = comparePow(i, n, m);
            if (cmp == 0) return i;
            if (cmp > 0) break;
        }
        return -1;
    }

    // Optimal: binary search over [1..m]
    static int nthRootOptimal(int n, int m) {
        if (n <= 0 || m < 0) {
            return -1;
        }
        if (m == 0) return 0;
        int low = 1, high = m;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = comparePow(mid, n, m);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(nthRootBrute(3, 27));
        System.out.println(nthRootOptimal(4, 69));
        System.out.println(nthRootOptimal(2, 144));
    }
}
