/**
 * Problem: Answer offline queries [x, limit] returning max (x ^ num) for num <= limit (else -1)
 * Difficulty: Hard
 * Pattern: Offline Sorting + Binary Trie
 * Approach: Sort nums ascending and queries by limit ascending; insert valid nums incrementally into binary trie.
 * TC: O((N + Q) log N + 32 * (N + Q))
 * SC: O(32 * N + Q)
 */

import java.util.Arrays;
import java.util.Comparator;

class MaximumXORWithAnElement {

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

    static int queryMax(Node root, int x) {
        Node cur = root;
        int ans = 0;
        for (int b = 30; b >= 0; b--) {
            int v = (x >> b) & 1;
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

    static int[] maximizeXor(int[] nums, int[][] queries) {
        int[] a = Arrays.copyOf(nums, nums.length);
        Arrays.sort(a);
        int qLen = queries.length;
        int[][] qSort = new int[qLen][3];
        for (int i = 0; i < qLen; i++) {
            qSort[i] = new int[]{queries[i][0], queries[i][1], i};
        }
        Arrays.sort(qSort, Comparator.comparingInt(q -> q[1]));
        Node root = new Node();
        int[] ans = new int[qLen];
        int idx = 0;
        for (int[] q : qSort) {
            while (idx < a.length && a[idx] <= q[1]) insert(root, a[idx++]);
            ans[q[2]] = (idx == 0) ? -1 : queryMax(root, q[0]);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maximizeXor(new int[]{0,1,2,3,4}, new int[][]{{3,1},{1,3},{5,6}})));
        System.out.println(Arrays.toString(maximizeXor(new int[]{5,2,4,6,6,3}, new int[][]{{12,4},{8,1},{6,3}})));
    }
}
