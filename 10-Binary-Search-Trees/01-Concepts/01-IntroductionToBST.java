/**
 * Problem: Verify whether a given array can be the inorder traversal of a valid BST
 * Difficulty: Easy
 * Pattern: BST Inorder Property
 * Approach: A BST inorder traversal is strictly increasing; verify adjacent elements.
 * TC: O(N)
 * SC: O(1)
 */

class IntroductionToBST {

    // Optimal: check strictly increasing order
    static boolean isBSTInorder(int[] arr) {
        if (arr == null || arr.length <= 1) return true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] <= arr[i - 1]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isBSTInorder(new int[]{8, 14, 45, 64, 100}));
        System.out.println(isBSTInorder(new int[]{1, 3, 2, 4}));
        System.out.println(isBSTInorder(new int[]{5, 5}));
    }
}
