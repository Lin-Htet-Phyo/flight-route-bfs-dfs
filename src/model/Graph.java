package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private int nodes;
    private List<List<Integer>> adjacencyList;
    private Map<Integer, Airport> airports; // Map node → airport info

    public Graph(int nodes) {
        this.nodes = nodes;
        adjacencyList = new ArrayList<>();
        airports = new HashMap<>();
        for (int i = 0; i < nodes; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add airport info
    public void addAirport(int id, String name) {
        airports.put(id, new Airport(id, name));
    }

    // Add flight route (undirected for simplicity)
    public void addRoute(int u, int v) {
        adjacencyList.get(u).add(v);
        adjacencyList.get(v).add(u);
    }


    public int getNodes() {
        return nodes;
    }

    public List<Integer> getNeighbors(int node) {
        return adjacencyList.get(node);
    }

    public Airport getAirport(int id) {
        return airports.get(id);
    }
}
