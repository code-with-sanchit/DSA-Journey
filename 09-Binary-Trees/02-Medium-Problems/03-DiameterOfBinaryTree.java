/**
 * Problem: Find the diameter (longest path in edges) between any two nodes in a binary tree
 * Difficulty: Easy
 * Pattern: Bottom-Up Height DFS
 * Approach: Compute lh + rh at every node from scratch as brute, or update max during one height DFS.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(H)
 */

class DiameterOfBinaryTree {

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

    // Brute: compute left and right heights separately at every node
    static int height(Node r) {
        if (r == null) return 0;
        return 1 + Math.max(height(r.left), height(r.right));
    }

    static int diameterBrute(Node r) {
        if (r == null) return 0;
        int through = height(r.left) + height(r.right);
        return Math.max(through, Math.max(diameterBrute(r.left), diameterBrute(r.right)));
    }

    // Optimal: update diameter array while returning subtree height
    static int dfs(Node r, int[] best) {
        if (r == null) return 0;
        int lh = dfs(r.left, best);
        int rh = dfs(r.right, best);
        best[0] = Math.max(best[0], lh + rh);
        return 1 + Math.max(lh, rh);
    }

    static int diameterOptimal(Node r) {
        int[] best = new int[1];
        dfs(r, best);
        return best[0];
    }

    public static void main(String[] args) {
        System.out.println(diameterBrute(sampleTree()));
        System.out.println(diameterOptimal(new Node(1, new Node(2), null)));
        System.out.println(diameterOptimal(null));
    }
}
