/**
 * Problem: Count connected components (provinces) from an adjacency matrix
 * Difficulty: Medium
 * Pattern: Matrix DFS
 * Approach: Visit every unvisited city using DFS over matrix rows and increment province count.
 * TC: O(N^2)
 * SC: O(N)
 */

class NumberOfProvinces {

    static void dfs(int u, int[][] mat, boolean[] vis) {
        vis[u] = true;
        for (int v = 0; v < mat.length; v++) {
            if (mat[u][v] == 1 && !vis[v]) dfs(v, mat, vis);
        }
    }

    static int findCircleNum(int[][] isConnected) {
        if (isConnected == null || isConnected.length == 0) return 0;
        int n = isConnected.length, provinces = 0;
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                dfs(i, isConnected, vis);
                provinces++;
            }
        }
        return provinces;
    }

    public static void main(String[] args) {
        System.out.println(findCircleNum(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
        System.out.println(findCircleNum(new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
    }
}
