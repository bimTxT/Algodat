# Package `graph`

Implementasi struktur data **Weighted & Unweighted Graph** berbasis *Adjacency List* (`Edge`) yang mendukung graph berarah (*directed*) maupun tak berarah (*undirected*), traversal BFS/DFS, *Shortest Path* (Dijkstra), dan *Minimum Spanning Tree* (Prim & Kruskal).

## Daftar Kelas

| Kelas | Jenis | Deskripsi |
|---|---|---|
| `Edge` | `class` | Representasi sisi berbobot (`src`, `dest`, `weight`) yang mengimplementasikan `Comparable<Edge>` |
| `GraphADT` | `interface` | Kontrak dasar graph (`addEdge`, `getVertices`, `isDirected`, `bfs`, `dfs`, `dijkstra`, `primMST`, `kruskalMST`, `display`) |
| `Graph` | `class` | Implementasi `GraphADT` memakai `queue.MyQueue<Integer>` (BFS), `stack.Stack` (DFS), `PriorityQueue` (Dijkstra/Prim), dan `UnionFind` internal (Kruskal) |

## Method Utama & Kompleksitas

| Method | Waktu | Ruang | Catatan |
|---|---|---|---|
| `Graph(int vertices)` / `Graph(int, boolean)` | $O(V)$ | $O(V)$ | Validasi `vertices >= 0` |
| `addEdge(int src, int dest)` | $O(1)$ amortized | $O(1)$ | Bobot default = `1` |
| `addEdge(int src, int dest, int weight)` | $O(1)$ amortized | $O(1)$ | Sisi 2 arah jika undirected |
| `getNeighbors(int)` / `getEdges(int)` / `getAllEdges()` | $O(\deg)$ / $O(1)$ | $O(\deg)$ / $O(1)$ | Daftar tetangga/sisi tak dapat diubah |
| `getTotalWeight(List<Edge>)` | $O(E)$ | $O(1)$ | Total bobot sekumpulan sisi |
| `bfs(int start)` / `bfs(int, boolean print)` | $O(V + E)$ | $O(V)$ | Menggunakan `queue.MyQueue<Integer>` |
| `dfs(int start)` / `dfs(int, boolean print)` | $O(V + E)$ | $O(V)$ | Menggunakan `stack.Stack` (iteratif) |
| `dijkstra(int start)` / `dijkstra(int, boolean)` / `printDijkstra(int)` | $O((V + E) \log V)$ | $O(V + E)$ | Bobot non-negatif; `Integer.MAX_VALUE` jika tak terjangkau |
| `primMST()` / `primMST(boolean print)` | $O((V + E) \log V)$ | $O(V + E)$ | Khusus undirected graph |
| `kruskalMST()` / `kruskalMST(boolean print)` | $O(E \log E)$ | $O(V + E)$ | Khusus undirected graph, Union-Find (path compression + rank) |
| `display()` | $O(V + E)$ | $O(1)$ | Cetak adjacency list beserta bobot |

## Contoh Penggunaan

```java
import graph.Edge;
import graph.Graph;
import java.util.Arrays;
import java.util.List;

Graph g = new Graph(4, false); // undirected weighted
g.addEdge(0, 1, 4);
g.addEdge(0, 2, 1);
g.addEdge(2, 1, 2);
g.addEdge(1, 3, 1);
g.addEdge(2, 3, 5);

System.out.println(g.bfs(0));                        // [0, 1, 2, 3]
System.out.println(g.dfs(0));                        // [0, 1, 2, 3]
System.out.println(Arrays.toString(g.dijkstra(0)));  // [0, 3, 1, 4]

List<Edge> prim = g.primMST();
List<Edge> kruskal = g.kruskalMST();
System.out.println("MST weight: " + Graph.getTotalWeight(prim) + " == " + Graph.getTotalWeight(kruskal));
```
