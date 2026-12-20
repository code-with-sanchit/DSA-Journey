/**
 * Problem: Recover a BST in which exactly two node values were swapped by mistake
 * Difficulty: Medium
 * Pattern: Inorder Inversion Detection
 * Approach: Track prev, first, middle, and last nodes during inorder DFS, then swap the misplaced pair.
 * TC: O(N)
 * SC: O(H)
 */

class RecoverBST {

    static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
        Node(int val, Node left, Node right) { this.val = val; this.left = left; this.right = right; }
    }

    static Node sampleBST() {
        return new Node(8,
                new Node(4, new Node(2), new Node(6)),
                new Node(12, new Node(10), new Node(14)));
    }

    static class State {
        Node prev, first, middle, last;
    }

    static void inorder(Node r, State s) {
        if (r == null) return;
        inorder(r.left, s);
        if (s.prev != null && r.val < s.prev.val) {
            if (s.first == null) {
                s.first = s.prev;
                s.middle = r;
            } else {
                s.last = r;
            }
        }
        s.prev = r;
        inorder(r.right, s);
    }

    // Optimal: handle both adjacent (first, middle) and non-adjacent (first, last) swaps
    static void recover(Node root) {
        State s = new State();
        inorder(root, s);
        Node a = s.first;
        Node b = (s.last != null) ? s.last : s.middle;
        if (a != null && b != null) {
            int tmp = a.val;
            a.val = b.val;
            b.val = tmp;
        }
    }

    public static void main(String[] args) {
        Node r = new Node(3, new Node(1), new Node(4, new Node(2), null));
        recover(r);
        System.out.println(r.val + " " + r.right.val + " " + r.right.left.val);
        Node r2 = new Node(1, new Node(3, null, new Node(2)), null);
        recover(r2);
        System.out.println(r2.val + " " + r2.left.val + " " + r2.left.right.val);
    }
}
