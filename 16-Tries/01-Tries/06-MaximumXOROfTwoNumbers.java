/**
 * Problem: Find the maximum XOR of any two elements in a non-negative integer array
 * Difficulty: Medium
 * Pattern: Binary Bitwise Trie
 * Approach: Check every pair as brute, or insert 31-bit paths into a binary trie and greedily pick opposite bits.
 * TC: O(N^2) brute, O(32 * N) optimal
 * SC: O(1) brute, O(32 * N) optimal
 */

class MaximumXOROfTwoNumbers {

    // Brute: try every pair
    static int maxXorBrute(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                best = Math.max(best, nums[i] ^ nums[j]);
            }
        }
        return best;
    }

    // Optimal: binary trie greedily chooses opposite bit from MSB to LSB
    static class Node {
        Node[] bit = new Node[2];
    }

    static void insert(Node root, int num) {
        Node cur = root;
        for (int b = 30; b >= 0; b--) {
            int v = (num >> b) & 1;
            if (cur.bit[v] == null) cur.bit[v] = new Node();
            cur = cur.bit[v];
        }
    }

    static int bestXor(Node root, int num) {
        Node cur = root;
        int ans = 0;
        for (int b = 30; b >= 0; b--) {
            int v = (num >> b) & 1;
            int opp = 1 - v;
            if (cur.bit[opp] != null) {
                ans |= (1 << b);
                cur = cur.bit[opp];
            } else {
                cur = cur.bit[v];
            }
        }
        return ans;
    }

    static int maxXorOptimal(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        Node root = new Node();
        for (int n : nums) insert(root, n);
        int best = 0;
        for (int n : nums) best = Math.max(best, bestXor(root, n));
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxXorBrute(new int[]{3, 10, 5, 25, 2, 8}));
        System.out.println(maxXorOptimal(new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}));
    }
}
