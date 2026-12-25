import graph.Edge;
import graph.Graph;
import java.util.List;

/**
 * Demo lengkap penggunaan package {@code graph}:
 * BFS, DFS, Dijkstra Shortest Path, Prim MST, dan Kruskal MST.
 */
public class MainGraph {
    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO GRAPH ===");

        System.out.println("\n1. Traversal Graf Tak-Berarah (Unweighted, 6 Vertex):");
        Graph ug = new Graph(6, false);
        ug.addEdge(0, 1);
        ug.addEdge(0, 2);
        ug.addEdge(1, 3);
        ug.addEdge(1, 4);
        ug.addEdge(2, 5);
        ug.addEdge(3, 5);
        ug.display();
        System.out.println("BFS dari vertex 0 : " + ug.bfs(0));
        System.out.println("DFS dari vertex 0 : " + ug.dfs(0));

        System.out.println("\n2. Graf Berbobot Tak-Berarah (Weighted, 6 Vertex):");
        Graph wg = new Graph(6, false);
        wg.addEdge(0, 1, 4);
        wg.addEdge(0, 2, 2);
        wg.addEdge(1, 2, 1);
        wg.addEdge(1, 3, 5);
        wg.addEdge(2, 3, 8);
        wg.addEdge(2, 4, 10);
        wg.addEdge(3, 4, 2);
        wg.addEdge(3, 5, 6);
        wg.addEdge(4, 5, 3);
        wg.display();

        System.out.println("\n3. Dijkstra Shortest Path:");
        wg.printDijkstra(0);

        System.out.println("\n4. Minimum Spanning Tree - Prim:");
        List<Edge> prim = wg.primMST(true);

        System.out.println("\n5. Minimum Spanning Tree - Kruskal (Union-Find):");
        List<Edge> kruskal = wg.kruskalMST(true);

        System.out.println("\nValidasi Total Bobot MST (Prim == Kruskal): "
                + (Graph.getTotalWeight(prim) == Graph.getTotalWeight(kruskal)));
    }
}
