/**
 * Problem: Search for a target value in a Binary Search Tree
 * Difficulty: Easy
 * Pattern: BST Guided Search
 * Approach: Recursive search or iterative loop descending left/right using BST ordering.
 * TC: O(H)
 * SC: O(H) recursive, O(1) iterative
 */

class SearchInBST {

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

    // Recursive BST search
    static Node searchRec(Node r, int target) {
        if (r == null || r.val == target) return r;
        return (target < r.val) ? searchRec(r.left, target) : searchRec(r.right, target);
    }

    // Optimal iterative BST search in O(1) space
    static Node searchIter(Node root, int target) {
        Node cur = root;
        while (cur != null && cur.val != target) {
            cur = (target < cur.val) ? cur.left : cur.right;
        }
        return cur;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        System.out.println(searchRec(r, 6).val);
        System.out.println(searchIter(r, 14).val);
        System.out.println(searchIter(r, 99));
    }
}
