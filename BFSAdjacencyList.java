import java.util.*;

public class GraphBFS {
    private final List<Integer>[] adj;

    @SuppressWarnings("unchecked")
    public GraphBFS(int n) {
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
    }

    public void addEdge(int u, int v) {
        // For undirected graph: add both ways
        adj[u].add(v);
        adj[v].add(u);
    }

    public List<Integer> bfs(int start) {
        int n = adj.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            order.add(node);

            for (int nei : adj[node]) {
                if (!visited[nei]) {
                    visited[nei] = true;
                    q.add(nei);
                }
            }
        }
        return order;
    }
}
