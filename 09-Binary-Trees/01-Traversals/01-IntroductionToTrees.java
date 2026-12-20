/**
 * Problem: Compute maximum number of nodes possible at level i (1-indexed) of a binary tree
 * Difficulty: Easy
 * Pattern: Binary Tree Basics
 * Approach: Level i holds at most 2^(i - 1) nodes.
 * TC: O(1)
 * SC: O(1)
 */

class IntroductionToTrees {

    // Brute: multiply by 2 in a loop
    static long maxNodesBrute(int level) {
        if (level <= 0) return 0;
        long ans = 1;
        for (int i = 1; i < level; i++) ans *= 2;
        return ans;
    }
}
