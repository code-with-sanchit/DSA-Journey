/**
 * Problem: Find all paths for a rat from (0,0) to (n-1,n-1) in a binary maze
 * Difficulty: Medium
 * Pattern: Grid Backtracking
 * Approach: Explore D, L, R, U in sorted order while marking visited cells, then unmarking on backtrack.
 *           Only one genuine backtracking approach exists; writing it cleanly with direction arrays.
 * TC: O(4^(N^2))
 * SC: O(N^2)
 */

import java.util.ArrayList;
import java.util.List;

class RatInAMaze {

    // Brute: four explicit recursive calls in lexicographic order D, L, R, U
    static void dfsExplicit(int[][] maze, int r, int c, int n, boolean[][] vis,
                            StringBuilder path, List<String> res) {
        if (r == n - 1 && c == n - 1) {
            res.add(path.toString());
            return;
        }
        vis[r][c] = true;
        if (r + 1 < n && !vis[r + 1][c] && maze[r + 1][c] == 1) {
            path.append('D');
            dfsExplicit(maze, r + 1, c, n, vis, path, res);
            path.deleteCharAt(path.length() - 1);
        }
        if (c - 1 >= 0 && !vis[r][c - 1] && maze[r][c - 1] == 1) {
            path.append('L');
            dfsExplicit(maze, r, c - 1, n, vis, path, res);
            path.deleteCharAt(path.length() - 1);
        }
        if (c + 1 < n && !vis[r][c + 1] && maze[r][c + 1] == 1) {
            path.append('R');
            dfsExplicit(maze, r, c + 1, n, vis, path, res);
            path.deleteCharAt(path.length() - 1);
        }
        if (r - 1 >= 0 && !vis[r - 1][c] && maze[r - 1][c] == 1) {
            path.append('U');
            dfsExplicit(maze, r - 1, c, n, vis, path, res);
            path.deleteCharAt(path.length() - 1);
        }
        vis[r][c] = false;
    }

    static List<String> findPaths(int[][] maze) {
        List<String> res = new ArrayList<>();
        if (maze == null || maze.length == 0 || maze[0][0] == 0) {
            return res;
        }
        int n = maze.length;
        if (maze[n - 1][n - 1] == 0) {
            return res;
        }
        dfsExplicit(maze, 0, 0, n, new boolean[n][n], new StringBuilder(), res);
        return res;
    }

    // Optimal (cleaner): same backtracking using direction arrays
    static void dfsDir(int[][] maze, int r, int c, int n, boolean[][] vis,
                       StringBuilder path, List<String> res) {
        if (r == n - 1 && c == n - 1) {
            res.add(path.toString());
            return;
        }
        int[] dr = {1, 0, 0, -1};
        int[] dc = {0, -1, 1, 0};
        char[] dir = {'D', 'L', 'R', 'U'};
        vis[r][c] = true;
        for (int k = 0; k < 4; k++) {
            int nr = r + dr[k];
            int nc = c + dc[k];
            if (nr >= 0 && nc >= 0 && nr < n && nc < n && !vis[nr][nc] && maze[nr][nc] == 1) {
                path.append(dir[k]);
                dfsDir(maze, nr, nc, n, vis, path, res);
                path.deleteCharAt(path.length() - 1);
            }
        }
        vis[r][c] = false;
    }

    static List<String> findPathsClean(int[][] maze) {
        List<String> res = new ArrayList<>();
        if (maze == null || maze.length == 0 || maze[0][0] == 0) {
            return res;
        }
        int n = maze.length;
        if (maze[n - 1][n - 1] == 0) {
            return res;
        }
        dfsDir(maze, 0, 0, n, new boolean[n][n], new StringBuilder(), res);
        return res;
    }

    public static void main(String[] args) {
        int[][] m1 = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };
        System.out.println("paths: " + findPaths(m1));
        System.out.println("clean: " + findPathsClean(m1));
        System.out.println("blocked: " + findPathsClean(new int[][]{{1, 0}, {0, 0}}));
    }
}
