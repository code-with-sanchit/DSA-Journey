/**
 * Problem: Find the maximum sum along any non-empty path in a binary tree
 * Difficulty: Hard
 * Pattern: Bottom-Up DFS Contribution
 * Approach: At each node clamp negative child sums to 0, update global max with val + left + right, return best single branch.
 * TC: O(N)
 * SC: O(H)
 */

class MaximumPathSum {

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

    // Optimal: single DFS computing downward contribution and arch path sum
    static int dfs(Node r, int[] best) {
        if (r == null) return 0;
        int left = Math.max(0, dfs(r.left, best));
        int right = Math.max(0, dfs(r.right, best));
        best[0] = Math.max(best[0], r.val + left + right);
        return r.val + Math.max(left, right);
    }

    static int maxPathSum(Node root) {
        if (root == null) return 0;
        int[] best = {Integer.MIN_VALUE};
        dfs(root, best);
        return best[0];
    }

    public static void main(String[] args) {
        Node t = new Node(-10, new Node(9), new Node(20, new Node(15), new Node(7)));
        System.out.println(maxPathSum(t));
        System.out.println(maxPathSum(new Node(-3)));
        System.out.println(maxPathSum(sampleTree()));
    }
}
