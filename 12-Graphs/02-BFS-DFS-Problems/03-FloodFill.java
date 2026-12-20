/**
 * Problem: Flood-fill connected cells sharing the start pixel color with a new color
 * Difficulty: Easy
 * Pattern: Grid DFS
 * Approach: Skip if start already equals newColor; otherwise recursively recolor 4-directional matches.
 * TC: O(M * N)
 * SC: O(M * N)
 */

import java.util.Arrays;

class FloodFill {

    static void dfs(int[][] img, int r, int c, int orig, int color) {
        if (r < 0 || c < 0 || r >= img.length || c >= img[0].length || img[r][c] != orig) return;
        img[r][c] = color;
        dfs(img, r + 1, c, orig, color);
        dfs(img, r - 1, c, orig, color);
        dfs(img, r, c + 1, orig, color);
        dfs(img, r, c - 1, orig, color);
    }

    static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image == null || image.length == 0 || image[0].length == 0) return image;
        int orig = image[sr][sc];
        if (orig != color) dfs(image, sr, sc, orig, color);
        return image;
    }

    public static void main(String[] args) {
        int[][] img = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        System.out.println(Arrays.deepToString(floodFill(img, 1, 1, 2)));
        System.out.println(Arrays.deepToString(floodFill(new int[][]{{0, 0}, {0, 0}}, 0, 0, 0)));
    }
}
