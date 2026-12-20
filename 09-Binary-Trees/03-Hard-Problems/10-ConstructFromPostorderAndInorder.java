/**
 * Problem: Build a binary tree from unique postorder and inorder traversal arrays
 * Difficulty: Medium
 * Pattern: Divide and Conquer + Index Map
 * Approach: Root is postorder[postEnd]; use HashMap to locate root in inorder and recursively build subtrees.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.HashMap;
import java.util.Map;

class ConstructFromPostorderAndInorder {

    static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
        Node(int val, Node left, Node right) { this.val = val; this.left = left; this.right = right; }
    }

    static Node sampleTree() {
        return new Node(1,
                new Node(2, new Node(4), new Node(5)),
                new Node(3, new Node(6), new Node(7)));
    }

    static Node build(int[] post, int ps, int pe, int[] in, int is, int ie, Map<Integer, Integer> map) {
        if (ps > pe || is > ie) return null;
        Node root = new Node(post[pe]);
        int inRoot = map.get(root.val);
        int leftSize = inRoot - is;
        root.left = build(post, ps, ps + leftSize - 1, in, is, inRoot - 1, map);
        root.right = build(post, ps + leftSize, pe - 1, in, inRoot + 1, ie, map);
        return root;
    }

    // Optimal: O(1) inorder root split using HashMap
    static Node buildTree(int[] postorder, int[] inorder) {
        if (postorder == null || inorder == null || postorder.length != inorder.length) return null;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) map.put(inorder[i], i);
        return build(postorder, 0, postorder.length - 1, inorder, 0, inorder.length - 1, map);
    }

    public static void main(String[] args) {
        Node t = buildTree(new int[]{9, 15, 7, 20, 3}, new int[]{9, 3, 15, 20, 7});
        System.out.println(t.val + " -> " + t.left.val + ", " + t.right.val);
        System.out.println(t.right.left.val + ", " + t.right.right.val);
        System.out.println(buildTree(new int[0], new int[0]));
    }
}
