package service;

import model.Graph;

public class DFSService {
    private boolean[] visited;

    public void dfs(Graph graph, int start) {
        visited = new boolean[graph.getNodes()];
        System.out.print("DFS Exploration: ");
        dfsHelper(graph, start);
        System.out.println();
    }

    private void dfsHelper(Graph graph, int node) {
        visited[node] = true;
        System.out.print(graph.getAirport(node).getName() + " ");

        for (int neighbor : graph.getNeighbors(node)) {
            if (!visited[neighbor]) {
                dfsHelper(graph, neighbor);
            }
        }
    }
}
