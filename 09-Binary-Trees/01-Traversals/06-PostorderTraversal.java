/**
 * Problem: Return postorder traversal (Left -> Right -> Root) of a binary tree
 * Difficulty: Easy
 * Pattern: DFS Traversal
 * Approach: Recursive DFS or iterative reverse-preorder using a stack.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class PostorderTraversal {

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

    // Recursive postorder
    static void dfs(Node r, List<Integer> res) {
        if (r == null) return;
        dfs(r.left, res);
        dfs(r.right, res);
        res.add(r.val);
    }

    static List<Integer> postorderRec(Node root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }

    // Iterative postorder by reversing Root -> Right -> Left
    static List<Integer> postorderIter(Node root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Stack<Node> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            Node cur = st.pop();
            res.add(cur.val);
            if (cur.left != null) st.push(cur.left);
            if (cur.right != null) st.push(cur.right);
        }
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        Node root = sampleTree();
        System.out.println(postorderRec(root));
        System.out.println(postorderIter(root));
        System.out.println(postorderIter(null));
    }
}
