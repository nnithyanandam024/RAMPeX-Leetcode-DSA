class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            while (parent[u] != u) {
                parent[u] = parent[parent[u]];
                u = parent[u];
            }
            while (parent[v] != v) {
                parent[v] = parent[parent[v]];
                v = parent[v];
            }
            if (u != v) {
                parent[u] = v;
            }
        }
        while (parent[source] != source) {
            source = parent[source];
        }
        while (parent[destination] != destination) {
            destination = parent[destination];
        }
        return source == destination;
    }
}
