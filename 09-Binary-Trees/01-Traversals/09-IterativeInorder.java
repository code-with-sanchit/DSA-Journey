/**
 * Problem: Perform iterative inorder traversal using an explicit stack
 * Difficulty: Easy
 * Pattern: Stack DFS
 * Approach: Push left spine onto stack, pop and visit, then step into right subtree.
 * TC: O(N)
 * SC: O(H) worst case O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class IterativeInorder {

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

    // Explicit stack iterative inorder
    static List<Integer> inorder(Node root) {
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
        System.out.println(inorder(sampleTree()));
        System.out.println(inorder(new Node(1, new Node(2), null)));
        System.out.println(inorder(null));
    }
}
