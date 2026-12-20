/**
 * Problem: Check whether a given pair of traversal types uniquely determines a binary tree
 * Difficulty: Easy
 * Pattern: Tree Theory
 * Approach: Codes: 1=Preorder, 2=Inorder, 3=Postorder. Unique tree requires Inorder paired with Preorder or Postorder.
 * TC: O(1)
 * SC: O(1)
 */

class RequirementsToConstructUniqueBinaryTree {

    // Optimal O(1) rule: two distinct orders where exactly one is Inorder (2)
    static boolean isPossible(int a, int b) {
        if (a == b) return false;
        return a == 2 || b == 2;
    }

    public static void main(String[] args) {
        System.out.println("pre+in: " + isPossible(1, 2));
        System.out.println("in+post: " + isPossible(2, 3));
        System.out.println("pre+post: " + isPossible(1, 3));
    }
}
