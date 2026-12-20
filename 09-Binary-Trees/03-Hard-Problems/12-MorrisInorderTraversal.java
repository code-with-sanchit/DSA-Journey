/**
 * Problem: Return inorder traversal of a binary tree in O(1) extra space using Morris threading
 * Difficulty: Hard
 * Pattern: Morris Threaded Traversal
 * Approach: Temporarily link inorder predecessor's right pointer to current node, then remove thread on return.
 * TC: O(N) amortized
 * SC: O(1) extra (excluding output)
 */

import java.util.ArrayList;
import java.util.List;

class MorrisInorderTraversal {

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

    // Optimal O(1) space Morris inorder traversal
    static List<Integer> morrisInorder(Node root) {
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
                    pred.right = cur;
                    cur = cur.left;
                } else {
                    pred.right = null;
                    res.add(cur.val);
                    cur = cur.right;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(morrisInorder(sampleTree()));
        System.out.println(morrisInorder(new Node(10)));
        System.out.println(morrisInorder(null));
    }
}
