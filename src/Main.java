import model.Graph;
import service.BFSService;
import service.DFSService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph(6);

        // Add airports
        graph.addAirport(0, "New York");
        graph.addAirport(1, "London");
        graph.addAirport(2, "Paris");
        graph.addAirport(3, "Tokyo");
        graph.addAirport(4, "Dubai");
        graph.addAirport(5, "Sydney");

        // Add routes
        graph.addRoute(0, 1); // New York ↔ London
        graph.addRoute(1, 2); // London ↔ Paris
        graph.addRoute(2, 3); // Paris ↔ Tokyo
        graph.addRoute(3, 4); // Tokyo ↔ Dubai
        graph.addRoute(4, 5); // Dubai ↔ Sydney
        graph.addRoute(0, 5); // New York ↔ Sydney

        // Services
        DFSService dfsService = new DFSService();
        BFSService bfsService = new BFSService();

        // Traversals
        dfsService.dfs(graph, 0); // DFS from New York
        bfsService.bfs(graph, 0); // BFS from New York

        // Shortest path example
        bfsService.findShortestPath(graph, 0, 3); // New York → Tokyo
    }
}