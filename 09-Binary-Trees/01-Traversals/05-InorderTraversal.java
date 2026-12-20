/**
 * Problem: Return inorder traversal (Left -> Root -> Right) of a binary tree
 * Difficulty: Easy
 * Pattern: DFS Traversal
 * Approach: Recursive DFS or iterative stack diving left before visiting root.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class InorderTraversal {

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

    // Recursive inorder
    static void dfs(Node r, List<Integer> res) {
        if (r == null) return;
        dfs(r.left, res);
        res.add(r.val);
        dfs(r.right, res);
    }

    static List<Integer> inorderRec(Node root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }

    // Iterative inorder with explicit stack
    static List<Integer> inorderIter(Node root) {
        List<Integer> res = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        Node cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            res.add(cur.val);
            cur = cur.right;
        }
        return res;
    }

    public static void main(String[] args) {
        Node root = sampleTree();
        System.out.println(inorderRec(root));
        System.out.println(inorderIter(root));
        System.out.println(inorderIter(null));
    }
}
