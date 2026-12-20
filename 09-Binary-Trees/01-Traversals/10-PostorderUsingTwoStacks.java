/**
 * Problem: Perform iterative postorder traversal using two stacks
 * Difficulty: Easy
 * Pattern: Two-Stack DFS
 * Approach: Run modified preorder (Root-Right-Left) pushing onto stack2, then pop stack2.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class PostorderUsingTwoStacks {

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

    // Two stacks: st1 drives traversal, st2 reverses output order
    static List<Integer> postorder(Node root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Stack<Node> st1 = new Stack<>(), st2 = new Stack<>();
        st1.push(root);
        while (!st1.isEmpty()) {
            Node cur = st1.pop();
            st2.push(cur);
            if (cur.left != null) st1.push(cur.left);
            if (cur.right != null) st1.push(cur.right);
        }
        while (!st2.isEmpty()) res.add(st2.pop().val);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(postorder(sampleTree()));
        System.out.println(postorder(new Node(5)));
        System.out.println(postorder(null));
    }
}
