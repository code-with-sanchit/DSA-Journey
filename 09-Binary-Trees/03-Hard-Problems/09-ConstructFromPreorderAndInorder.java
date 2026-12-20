/**
 * Problem: Build a binary tree from unique preorder and inorder traversal arrays
 * Difficulty: Medium
 * Pattern: Divide and Conquer + Index Map
 * Approach: Root comes from preorder[preStart]; locate it in inorder map in O(1) to split left/right subtrees.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.HashMap;
import java.util.Map;

class ConstructFromPreorderAndInorder {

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

    static Node build(int[] pre, int ps, int pe, int[] in, int is, int ie, Map<Integer, Integer> idxMap) {
        if (ps > pe || is > ie) return null;
        Node root = new Node(pre[ps]);
        int inRoot = idxMap.get(root.val);
        int leftSize = inRoot - is;
        root.left = build(pre, ps + 1, ps + leftSize, in, is, inRoot - 1, idxMap);
        root.right = build(pre, ps + leftSize + 1, pe, in, inRoot + 1, ie, idxMap);
        return root;
    }

    // Optimal: O(1) inorder index lookup using HashMap
    static Node buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length != inorder.length) return null;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) map.put(inorder[i], i);
        return build(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, map);
    }

    public static void main(String[] args) {
        Node t = buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7});
        System.out.println(t.val + " -> " + t.left.val + ", " + t.right.val);
        System.out.println(t.right.left.val + ", " + t.right.right.val);
        System.out.println(buildTree(new int[0], new int[0]));
    }
}
