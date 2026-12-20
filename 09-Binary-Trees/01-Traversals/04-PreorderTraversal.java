/**
 * Problem: Return preorder traversal (Root -> Left -> Right) of a binary tree
 * Difficulty: Easy
 * Pattern: DFS Traversal
 * Approach: Recursive DFS or iterative stack pushing right child before left child.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class PreorderTraversal {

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

    // Recursive preorder
    static void dfs(Node r, List<Integer> res) {
        if (r == null) return;
        res.add(r.val);
        dfs(r.left, res);
        dfs(r.right, res);
    }

    static List<Integer> preorderRec(Node root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }
}
