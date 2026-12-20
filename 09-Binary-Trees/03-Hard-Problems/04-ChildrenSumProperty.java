/**
 * Problem: Convert a binary tree (by only incrementing node values) so every non-leaf equals sum of its children
 * Difficulty: Hard
 * Pattern: Two-Phase Tree DFS
 * Approach: On the way down raise smaller children to parent value; on unwind set parent to sum of children.
 * TC: O(N)
 * SC: O(H)
 */

class ChildrenSumProperty {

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

    // Optimal single DFS updating down then fixing parent on unwind
    static void convert(Node root) {
        if (root == null) return;
        int childSum = 0;
        if (root.left != null) childSum += root.left.val;
        if (root.right != null) childSum += root.right.val;
        if (childSum >= root.val) {
            root.val = childSum;
        } else {
            if (root.left != null) root.left.val = root.val;
            if (root.right != null) root.right.val = root.val;
        }
        convert(root.left);
        convert(root.right);
        int total = 0;
        if (root.left != null) total += root.left.val;
        if (root.right != null) total += root.right.val;
        if (root.left != null || root.right != null) root.val = total;
    }

    public static void main(String[] args) {
        Node t = new Node(50, new Node(7, new Node(3), new Node(5)), new Node(2, new Node(1), new Node(30)));
        convert(t);
        System.out.println(t.val + " = " + t.left.val + " + " + t.right.val);
        Node t2 = new Node(10, new Node(2), new Node(3));
        convert(t2);
        System.out.println(t2.val + " = " + t2.left.val + " + " + t2.right.val);
    }
}
