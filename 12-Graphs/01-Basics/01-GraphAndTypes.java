/**
 * Problem: Compute number of distinct undirected simple graphs possible on N vertices
 * Difficulty: Easy
 * Pattern: Graph Theory Basics
 * Approach: An N-vertex graph has N*(N-1)/2 possible edges, each present or absent -> 2^(edges).
 * TC: O(1)
 * SC: O(1)
 */

class GraphAndTypes {

    // Optimal: 2^(n*(n-1)/2) simple undirected graphs
    static long countUndirectedGraphs(int n) {
        if (n <= 0) return 0;
        long edges = (long) n * (n - 1) / 2;
        return 1L << edges;
    }

    public static void main(String[] args) {
        System.out.println(countUndirectedGraphs(2));
        System.out.println(countUndirectedGraphs(3));
        System.out.println(countUndirectedGraphs(4));
    }
}
