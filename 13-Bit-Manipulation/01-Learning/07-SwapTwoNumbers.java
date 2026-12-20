/**
 * Problem: Swap two integers without using a third temporary variable
 * Difficulty: Easy
 * Pattern: XOR Swap
 * Approach: Apply a^=b, b^=a, a^=b (when indices/references differ).
 * TC: O(1)
 * SC: O(1)
 */

import java.util.Arrays;

class SwapTwoNumbers {

    static int[] swapXor(int a, int b) {
        a ^= b;
        b ^= a;
        a ^= b;
        return new int[]{a, b};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(swapXor(5, 9)));
        System.out.println(Arrays.toString(swapXor(-3, 12)));
    }
}
