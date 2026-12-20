/**
 * Problem: Simulate colliding asteroids (positive moves right, negative moves left)
 * Difficulty: Medium
 * Pattern: Stack Simulation
 * Approach: Maintain surviving asteroids on a stack; resolve collisions whenever top > 0 and incoming < 0.
 *           Only one linear simulation approach naturally models the chain collisions.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.Arrays;
import java.util.Stack;

class AsteroidCollision {

    // Optimal: each asteroid is pushed and popped at most once
    static int[] collide(int[] asteroids) {
        if (asteroids == null || asteroids.length == 0) return new int[0];
        Stack<Integer> st = new Stack<>();
        for (int cur : asteroids) {
            boolean alive = true;
            while (alive && !st.isEmpty() && st.peek() > 0 && cur < 0) {
                int absCur = -cur;
                if (st.peek() < absCur) {
                    st.pop();
                } else if (st.peek() == absCur) {
                    st.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }
            if (alive) st.push(cur);
        }
        int[] res = new int[st.size()];
        for (int i = res.length - 1; i >= 0; i--) res[i] = st.pop();
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(collide(new int[]{5, 10, -5})));
        System.out.println(Arrays.toString(collide(new int[]{8, -8})));
        System.out.println(Arrays.toString(collide(new int[]{10, 2, -5})));
    }
}
