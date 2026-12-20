/**
 * Problem: Count total page faults using LRU page replacement for a given cache capacity
 * Difficulty: Medium
 * Pattern: LinkedHashSet Recency Queue
 * Approach: Maintain pages in insertion/recency order; refresh on hit and evict oldest on fault when full.
 * TC: O(N)
 * SC: O(capacity)
 */

import java.util.Iterator;
import java.util.LinkedHashSet;

class LRUPageReplacement {

    static int pageFaults(int[] pages, int capacity) {
        if (pages == null || pages.length == 0 || capacity <= 0) return 0;
        LinkedHashSet<Integer> cache = new LinkedHashSet<>();
        int faults = 0;
        for (int p : pages) {
            if (cache.contains(p)) {
                cache.remove(p);
                cache.add(p);
            } else {
                faults++;
                if (cache.size() == capacity) {
                    Iterator<Integer> it = cache.iterator();
                    it.next();
                    it.remove();
                }
                cache.add(p);
            }
        }
        return faults;
    }

    public static void main(String[] args) {
        System.out.println(pageFaults(new int[]{5, 0, 1, 3, 2, 4, 1, 0, 5}, 4));
        System.out.println(pageFaults(new int[]{7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2}, 4));
    }
}
