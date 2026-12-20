/**
 * Problem: Implement Disjoint Set Union (Union-Find) with path compression and union by rank/size
 * Difficulty: Medium
 * Pattern: Union-Find Data Structure
 * Approach: Compress parent paths in find() and attach smaller tree under larger root during union().
 * TC: O(alpha(N)) amortized per op
 * SC: O(N)
 */

class DisjointSet {

    static class DSU {
        int[] parent, rank, size;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
        boolean unionBySize(int a, int b) {
            int pa = find(a), pb = find(b);
            if (pa == pb) return false;
            if (size[pa] < size[pb]) {
                parent[pa] = pb;
                size[pb] += size[pa];
            } else {
                parent[pb] = pa;
                size[pa] += size[pb];
            }
            return true;
        }
    }

    static void demo(DSU dsu) {
        dsu.unionBySize(0, 1);
        dsu.unionBySize(1, 2);
        dsu.unionBySize(3, 4);
    }

    public static void main(String[] args) {
        DSU dsu = new DSU(5);
        demo(dsu);
        System.out.println("0==2: " + (dsu.find(0) == dsu.find(2)));
        System.out.println("0==4: " + (dsu.find(0) == dsu.find(4)));
        dsu.unionBySize(2, 4);
        System.out.println("after merge 0==4: " + (dsu.find(0) == dsu.find(4)));
    }
}
