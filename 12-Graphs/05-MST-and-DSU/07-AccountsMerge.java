/**
 * Problem: Merge user accounts that share at least one email address and sort emails
 * Difficulty: Hard
 * Pattern: Union-Find Grouping
 * Approach: Map each email to first account index; union subsequent accounts sharing that email, then group and sort.
 * TC: O(N * K log(N * K))
 * SC: O(N * K)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class AccountsMerge {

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

    static List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DSU dsu = new DSU(n);
        Map<String, Integer> emailToAcc = new HashMap<>();
        for (int i = 0; i < n; i++) {
            List<String> acc = accounts.get(i);
            for (int j = 1; j < acc.size(); j++) {
                String email = acc.get(j);
                if (emailToAcc.containsKey(email)) {
                    dsu.unionBySize(i, emailToAcc.get(email));
                } else {
                    emailToAcc.put(email, i);
                }
            }
        }
        Map<Integer, List<String>> grouped = new HashMap<>();
        for (Map.Entry<String, Integer> e : emailToAcc.entrySet()) {
            int root = dsu.find(e.getValue());
            grouped.computeIfAbsent(root, k -> new ArrayList<>()).add(e.getKey());
        }
        List<List<String>> res = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> e : grouped.entrySet()) {
            List<String> emails = e.getValue();
            Collections.sort(emails);
            List<String> merged = new ArrayList<>();
            merged.add(accounts.get(e.getKey()).get(0));
            merged.addAll(emails);
            res.add(merged);
        }
        return res;
    }

    public static void main(String[] args) {
        List<List<String>> accs = Arrays.asList(
            Arrays.asList("John", "a@m.com", "b@m.com"),
            Arrays.asList("John", "c@m.com"),
            Arrays.asList("John", "a@m.com", "d@m.com"),
            Arrays.asList("Mary", "m@m.com")
        );
        System.out.println(accountsMerge(accs));
    }
}
