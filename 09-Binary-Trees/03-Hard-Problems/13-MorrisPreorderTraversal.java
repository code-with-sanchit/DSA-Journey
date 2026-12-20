/**
 * Problem: Return preorder traversal of a binary tree in O(1) extra space using Morris threading
 * Difficulty: Hard
 * Pattern: Morris Threaded Traversal
 * Approach: Same threading as Morris inorder, except record cur.val right when creating the thread.
 * TC: O(N) amortized
 * SC: O(1) extra (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class MorrisPreorderTraversal {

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

    // Optimal O(1) space Morris preorder traversal
    static List<Integer> morrisPreorder(Node root) {
        List<Integer> res = new ArrayList<>();
        Node cur = root;
        while (cur != null) {
            if (cur.left == null) {
                res.add(cur.val);
                cur = cur.right;
            } else {
                Node pred = cur.left;
                while (pred.right != null && pred.right != cur) pred = pred.right;
                if (pred.right == null) {
                    res.add(cur.val);
                    pred.right = cur;
                    cur = cur.left;
                } else {
                    pred.right = null;
                    cur = cur.right;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(morrisPreorder(sampleTree()));
        System.out.println(morrisPreorder(new Node(10)));
        System.out.println(morrisPreorder(null));
    }
}
