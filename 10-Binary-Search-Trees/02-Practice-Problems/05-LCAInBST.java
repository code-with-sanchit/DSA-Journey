/**
 * Problem: Find the lowest common ancestor of two values in a BST
 * Difficulty: Medium
 * Pattern: BST Split Point
 * Approach: Descend left if both values < node, right if both > node; first split node is LCA.
 * TC: O(H)
 * SC: O(1) iterative
 */

class LCAInBST {

    static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
        Node(int val, Node left, Node right) { this.val = val; this.left = left; this.right = right; }
    }

    static Node sampleBST() {
        return new Node(8,
                new Node(4, new Node(2), new Node(6)),
                new Node(12, new Node(10), new Node(14)));
    }

    // Optimal iterative split-point walk
    static Node lca(Node root, int p, int q) {
        Node cur = root;
        while (cur != null) {
            if (p < cur.val && q < cur.val) cur = cur.left;
            else if (p > cur.val && q > cur.val) cur = cur.right;
            else return cur;
        }
        return null;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        System.out.println(lca(r, 2, 6).val);
        System.out.println(lca(r, 2, 14).val);
        System.out.println(lca(r, 10, 14).val);
    }
}
