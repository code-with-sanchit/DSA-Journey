/**
 * Problem: Compute Preorder, Inorder, and Postorder traversals in a single stack pass
 * Difficulty: Medium
 * Pattern: State-Machine Stack DFS
 * Approach: Push (node, state) pairs: state 1=preorder/go left, 2=inorder/go right, 3=postorder.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class PreInPostInOneTraversal {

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

    static class Pair {
        Node node;
        int state;
        Pair(Node node, int state) { this.node = node; this.state = state; }
    }

    // Single pass computing all three DFS orders together
    static List<List<Integer>> allThree(Node root) {
        List<Integer> pre = new ArrayList<>(), in = new ArrayList<>(), post = new ArrayList<>();
        if (root != null) {
            Stack<Pair> st = new Stack<>();
            st.push(new Pair(root, 1));
            while (!st.isEmpty()) {
                Pair p = st.pop();
                if (p.state == 1) {
                    pre.add(p.node.val);
                    p.state = 2;
                    st.push(p);
                    if (p.node.left != null) st.push(new Pair(p.node.left, 1));
                } else if (p.state == 2) {
                    in.add(p.node.val);
                    p.state = 3;
                    st.push(p);
                    if (p.node.right != null) st.push(new Pair(p.node.right, 1));
                } else {
                    post.add(p.node.val);
                }
            }
        }
        List<List<Integer>> res = new ArrayList<>();
        res.add(pre);
        res.add(in);
        res.add(post);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(allThree(sampleTree()));
        System.out.println(allThree(new Node(10)));
        System.out.println(allThree(null));
    }
}
