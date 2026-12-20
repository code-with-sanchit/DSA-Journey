/**
 * Problem: Perform iterative preorder traversal using an explicit stack
 * Difficulty: Easy
 * Pattern: Stack DFS
 * Approach: Pop node, visit it, push right child then left child so left is visited first.
 * TC: O(N)
 * SC: O(H) worst case O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class IterativePreorder {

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

    // Explicit stack iterative preorder
    static List<Integer> preorder(Node root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Stack<Node> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            Node cur = st.pop();
            res.add(cur.val);
            if (cur.right != null) st.push(cur.right);
            if (cur.left != null) st.push(cur.left);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(preorder(sampleTree()));
        System.out.println(preorder(new Node(1, null, new Node(2))));
        System.out.println(preorder(null));
    }
}
