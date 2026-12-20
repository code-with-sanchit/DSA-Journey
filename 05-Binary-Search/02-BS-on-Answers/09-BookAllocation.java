/**
 * Problem: Allocate contiguous books to M students minimizing the maximum pages assigned to any student
 * Difficulty: Hard
 * Pattern: Binary Search on Answer (Minimize Maximum)
 * Approach: Scan page limits [max..sum] as brute, or binary search checking how many students are needed.
 * TC: O(N * (sum - max)) brute, O(N log(sum - max)) optimal
 * SC: O(1)
 */

class BookAllocation {

    static int studentsNeeded(int[] pages, int limit) {
        int students = 1, cur = 0;
        for (int p : pages) {
            if (cur + p > limit) {
                students++;
                cur = p;
            } else {
                cur += p;
            }
        }
        return students;
    }

    // Brute: try every max-page limit from max(pages) to sum(pages)
    static int allocateBrute(int[] pages, int students) {
        if (pages == null || students <= 0 || students > pages.length) {
            return -1;
        }
        int low = 0, high = 0;
        for (int p : pages) {
            low = Math.max(low, p);
            high += p;
        }
        for (int lim = low; lim <= high; lim++) {
            if (studentsNeeded(pages, lim) <= students) return lim;
        }
        return high;
    }
}
