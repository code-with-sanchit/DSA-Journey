/**
 * Problem: Find maximum nesting depth of a valid parentheses string
 * Difficulty: Easy
 * Pattern: Running Balance Counter
 * Approach: Increment on '(' and decrement on ')', tracking the maximum counter value reached.
 * TC: O(N)
 * SC: O(1)
 */

class MaximumNestingDepthOfParentheses {

    // Optimal: single pass counter tracking peak nesting depth
    static int maxDepth(String s) {
        if (s == null || s.isEmpty()) return 0;
        int cur = 0, best = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                cur++;
                if (cur > best) best = cur;
            } else if (c == ')') {
                cur--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxDepth("(1+(2*3)+((8)/4))+1"));
        System.out.println(maxDepth("(1)+((2))+(((3)))"));
        System.out.println(maxDepth("1+2"));
    }
}
