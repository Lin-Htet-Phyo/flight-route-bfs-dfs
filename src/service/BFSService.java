package service;

import model.Graph;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BFSService {
    public void bfs(Graph graph, int start) {
        boolean[] visited = new boolean[graph.getNodes()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Shortest Exploration: ");
        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(graph.getAirport(node).getName() + " ");

            for (int neighbor : graph.getNeighbors(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Find shortest path between airports
    public void findShortestPath(Graph graph, int start, int target) {
        boolean[] visited = new boolean[graph.getNodes()];
        int[] parent = new int[graph.getNodes()];
        Arrays.fill(parent, -1);

        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            if (node == target) break;

            for (int neighbor : graph.getNeighbors(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = node;
                    queue.add(neighbor);
                }
            }
        }

        // Reconstruct path
        if (!visited[target]) {
            System.out.println("No route found!");
            return;
        }

        LinkedList<Integer> path = new LinkedList<>();
        for (int at = target; at != -1; at = parent[at]) {
            path.addFirst(at);
        }

        System.out.print("Shortest Path: ");
        for (int id : path) {
            System.out.print(graph.getAirport(id).getName() + " ");
        }
        System.out.println();
    }
}
