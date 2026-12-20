/**
 * Problem: Perform iterative postorder traversal using a single stack
 * Difficulty: Medium
 * Pattern: Single-Stack DFS
 * Approach: Track last visited node so parent is emitted only after its right subtree completes.
 * TC: O(N)
 * SC: O(H) worst case O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class PostorderUsingOneStack {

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

    // Single stack tracking last visited node
    static List<Integer> postorder(Node root) {
        List<Integer> res = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        Node cur = root, lastVisited = null;
        while (cur != null || !st.isEmpty()) {
            if (cur != null) {
                st.push(cur);
                cur = cur.left;
            } else {
                Node peek = st.peek();
                if (peek.right != null && lastVisited != peek.right) {
                    cur = peek.right;
                } else {
                    res.add(peek.val);
                    lastVisited = st.pop();
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(postorder(sampleTree()));
        System.out.println(postorder(new Node(1, null, new Node(2, new Node(3), null))));
        System.out.println(postorder(null));
    }
}
