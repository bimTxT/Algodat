package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import queue.MyQueue;
import stack.Stack;

/**
 * Implementasi struktur data Graph menggunakan Adjacency List berbasis {@link Edge}.
 * Mendukung graph berarah (directed) maupun tak-berarah (undirected),
 * berbobot (weighted) maupun tak-berbobot (default bobot = {@code 1}),
 * serta algoritma traversal {@link #bfs(int)} ({@link MyQueue}), {@link #dfs(int)} ({@link Stack}),
 * shortest path {@link #dijkstra(int)}, dan Minimum Spanning Tree ({@link #primMST()}, {@link #kruskalMST()}).
 */
public class Graph implements GraphADT {

    /**
     * Struktur data internal Union-Find (Disjoint Set Union) dengan optimasi
     * path compression dan union by rank untuk algoritma Kruskal.
     */
    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            for (int i = 0; i < n; i++) {
                this.parent[i] = i;
                this.rank[i] = 0;
            }
        }

        int find(int x) {
            if (this.parent[x] != x) {
                this.parent[x] = find(this.parent[x]);
            }
            return this.parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (this.rank[rootA] < this.rank[rootB]) {
                this.parent[rootA] = rootB;
            } else if (this.rank[rootA] > this.rank[rootB]) {
                this.parent[rootB] = rootA;
            } else {
                this.parent[rootB] = rootA;
                this.rank[rootA]++;
            }
            return true;
        }
    }

    private final int vertices;
    private final boolean directed;
    private final List<List<Edge>> adjacencyList;
    private final List<Edge> edgeList;

    /**
     * Membuat graph tak berarah (undirected) dengan jumlah simpul tertentu.
     *
     * @param vertices jumlah simpul (harus &gt;= 0)
     * @throws IllegalArgumentException jika {@code vertices < 0}
     */
    public Graph(int vertices) {
        this(vertices, false);
    }

    /**
     * Membuat graph baru dengan opsi berarah atau tak berarah.
     *
     * @param vertices jumlah simpul (harus &gt;= 0)
     * @param directed {@code true} untuk directed graph, {@code false} untuk undirected graph
     * @throws IllegalArgumentException jika {@code vertices < 0}
     */
    public Graph(int vertices, boolean directed) {
        if (vertices < 0) {
            throw new IllegalArgumentException("Jumlah vertex tidak boleh negatif.");
        }
        this.vertices = vertices;
        this.directed = directed;
        this.adjacencyList = new ArrayList<>(vertices);
        this.edgeList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
        }
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= this.vertices) {
            throw new IndexOutOfBoundsException(
                    "Vertex " + vertex + " di luar rentang valid [0, " + (this.vertices - 1) + "].");
        }
    }

    private void requireUndirected(String algorithmName) {
        if (this.directed) {
            throw new UnsupportedOperationException(
                    algorithmName + " hanya mendukung graf tak-berarah (undirected).");
        }
    }

    /**
     * Menambahkan sisi (edge) dengan bobot default {@code 1}.
     * Jika graph tak berarah dan {@code src != dest}, sisi balikan juga ditambahkan.
     *
     * @param src  simpul sumber
     * @param dest simpul tujuan
     * @throws IndexOutOfBoundsException jika {@code src} atau {@code dest} tidak valid
     */
    @Override
    public void addEdge(int src, int dest) {
        addEdge(src, dest, 1);
    }

    /**
     * Menambahkan sisi (edge) berbobot antara simpul {@code src} dan {@code dest}.
     * Jika graph tak berarah dan {@code src != dest}, sisi balikan dengan bobot sama juga ditambahkan.
     *
     * @param src    simpul sumber
     * @param dest   simpul tujuan
     * @param weight bobot sisi
     * @throws IndexOutOfBoundsException jika {@code src} atau {@code dest} tidak valid
     */
    @Override
    public void addEdge(int src, int dest, int weight) {
        validateVertex(src);
        validateVertex(dest);
        Edge forward = new Edge(src, dest, weight);
        this.adjacencyList.get(src).add(forward);
        this.edgeList.add(forward);
        if (!this.directed && src != dest) {
            this.adjacencyList.get(dest).add(new Edge(dest, src, weight));
        }
    }

    /**
     * Mengembalikan jumlah simpul (vertices) di dalam graph.
     *
     * @return jumlah simpul
     */
    @Override
    public int getVertices() {
        return this.vertices;
    }

    /**
     * Mengembalikan status arah graph.
     *
     * @return {@code true} jika directed, {@code false} jika undirected
     */
    @Override
    public boolean isDirected() {
        return this.directed;
    }

    /**
     * Mengambil daftar indeks tetangga (neighbors) dari sebuah simpul.
     *
     * @param vertex indeks simpul
     * @return unmodifiable list berisi indeks simpul-simpul tetangga
     * @throws IndexOutOfBoundsException jika {@code vertex} tidak valid
     */
    public List<Integer> getNeighbors(int vertex) {
        validateVertex(vertex);
        List<Integer> neighbors = new ArrayList<>();
        for (Edge edge : this.adjacencyList.get(vertex)) {
            neighbors.add(edge.getDest());
        }
        return Collections.unmodifiableList(neighbors);
    }

    /**
     * Mengambil daftar sisi keluar ({@link Edge}) dari sebuah simpul.
     *
     * @param vertex indeks simpul
     * @return unmodifiable list berisi sisi keluar dari {@code vertex}
     * @throws IndexOutOfBoundsException jika {@code vertex} tidak valid
     */
    public List<Edge> getEdges(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(this.adjacencyList.get(vertex));
    }

    /**
     * Mengambil daftar seluruh sisi unik yang telah ditambahkan ke graph.
     *
     * @return unmodifiable list berisi seluruh {@link Edge}
     */
    public List<Edge> getAllEdges() {
        return Collections.unmodifiableList(this.edgeList);
    }

    /**
     * Menghitung total bobot dari sekumpulan sisi ({@link Edge}).
     *
     * @param edges daftar sisi
     * @return jumlah bobot seluruh sisi dalam daftar
     */
    public static int getTotalWeight(List<Edge> edges) {
        if (edges == null) {
            return 0;
        }
        int total = 0;
        for (Edge edge : edges) {
            if (edge != null) {
                total += edge.getWeight();
            }
        }
        return total;
    }

    /**
     * Melakukan traversal Breadth-First Search (BFS) dari {@code startVertex}
     * menggunakan {@link queue.MyQueue} tanpa mencetak ke layar.
     *
     * @param startVertex indeks simpul awal
     * @return daftar urutan simpul yang dikunjungi
     */
    @Override
    public List<Integer> bfs(int startVertex) {
        return bfs(startVertex, false);
    }

    /**
     * Melakukan traversal Breadth-First Search (BFS) dari {@code startVertex}
     * menggunakan {@link queue.MyQueue} dengan opsi pencetakan urutan kunjungan.
     *
     * @param startVertex indeks simpul awal
     * @param print       {@code true} untuk mencetak urutan kunjungan ke keluaran standar
     * @return daftar urutan simpul yang dikunjungi
     * @throws IndexOutOfBoundsException jika {@code startVertex} tidak valid
     */
    public List<Integer> bfs(int startVertex, boolean print) {
        validateVertex(startVertex);

        boolean[] visited = new boolean[this.vertices];
        List<Integer> order = new ArrayList<>();
        MyQueue<Integer> queue = new MyQueue<>();

        visited[startVertex] = true;
        queue.enqueue(startVertex);

        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            order.add(current);

            for (Edge edge : this.adjacencyList.get(current)) {
                int neighbor = edge.getDest();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.enqueue(neighbor);
                }
            }
        }

        if (print) {
            printOrder("BFS", order);
        }

        return order;
    }

    /**
     * Melakukan traversal Depth-First Search (DFS) dari {@code startVertex}
     * menggunakan {@link stack.Stack} secara iteratif tanpa mencetak ke layar.
     *
     * @param startVertex indeks simpul awal
     * @return daftar urutan simpul yang dikunjungi
     */
    @Override
    public List<Integer> dfs(int startVertex) {
        return dfs(startVertex, false);
    }

    /**
     * Melakukan traversal Depth-First Search (DFS) dari {@code startVertex}
     * menggunakan {@link stack.Stack} secara iteratif dengan opsi pencetakan urutan kunjungan.
     *
     * @param startVertex indeks simpul awal
     * @param print       {@code true} untuk mencetak urutan kunjungan ke keluaran standar
     * @return daftar urutan simpul yang dikunjungi
     * @throws IndexOutOfBoundsException jika {@code startVertex} tidak valid
     */
    public List<Integer> dfs(int startVertex, boolean print) {
        validateVertex(startVertex);

        boolean[] visited = new boolean[this.vertices];
        List<Integer> order = new ArrayList<>();
        Stack stack = new Stack();

        stack.push(startVertex);

        while (!stack.isEmpty()) {
            int current = (int) stack.pop();
            if (visited[current]) {
                continue;
            }
            visited[current] = true;
            order.add(current);

            List<Edge> edges = this.adjacencyList.get(current);
            for (int i = edges.size() - 1; i >= 0; i--) {
                int neighbor = edges.get(i).getDest();
                if (!visited[neighbor]) {
                    stack.push(neighbor);
                }
            }
        }

        if (print) {
            printOrder("DFS", order);
        }

        return order;
    }

    /**
     * Menghitung jarak terpendek dari {@code startVertex} ke seluruh simpul lain
     * menggunakan algoritma Dijkstra (tanpa mencetak ke layar).
     *
     * @param startVertex indeks simpul awal
     * @return array jarak terpendek ({@link Integer#MAX_VALUE} jika tidak terjangkau)
     * @throws IndexOutOfBoundsException jika {@code startVertex} tidak valid
     * @throws IllegalArgumentException  jika graph memiliki sisi berbobot negatif
     */
    @Override
    public int[] dijkstra(int startVertex) {
        return dijkstra(startVertex, false);
    }

    /**
     * Menghitung jarak terpendek dari {@code startVertex} ke seluruh simpul lain
     * menggunakan algoritma Dijkstra dengan opsi pencetakan jarak serta jalur terpendek.
     *
     * @param startVertex indeks simpul awal
     * @param print       {@code true} untuk mencetak jarak dan jalur ke keluaran standar
     * @return array jarak terpendek ({@link Integer#MAX_VALUE} jika tidak terjangkau)
     * @throws IndexOutOfBoundsException jika {@code startVertex} tidak valid
     * @throws IllegalArgumentException  jika graph memiliki sisi berbobot negatif
     */
    public int[] dijkstra(int startVertex, boolean print) {
        validateVertex(startVertex);

        for (Edge edge : this.edgeList) {
            if (edge.getWeight() < 0) {
                throw new IllegalArgumentException(
                        "Algoritma Dijkstra tidak mendukung bobot negatif: " + edge);
            }
        }

        int[] dist = new int[this.vertices];
        int[] parent = new int[this.vertices];
        boolean[] visited = new boolean[this.vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[startVertex] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{startVertex, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            if (visited[u]) {
                continue;
            }
            visited[u] = true;

            for (Edge edge : this.adjacencyList.get(u)) {
                int v = edge.getDest();
                int weight = edge.getWeight();
                if (!visited[v] && dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        if (print) {
            printShortestPaths(startVertex, dist, parent);
        }

        return dist;
    }

    /**
     * Mencetak jarak dan jalur terpendek hasil algoritma Dijkstra dari {@code startVertex}.
     *
     * @param startVertex indeks simpul awal
     */
    public void printDijkstra(int startVertex) {
        dijkstra(startVertex, true);
    }

    private void printShortestPaths(int startVertex, int[] dist, int[] parent) {
        System.out.println("Dijkstra Shortest Path dari vertex " + startVertex + ":");
        for (int v = 0; v < this.vertices; v++) {
            if (dist[v] == Integer.MAX_VALUE) {
                System.out.println("  " + startVertex + " -> " + v + " : tidak terjangkau (INF)");
            } else {
                System.out.println("  " + startVertex + " -> " + v + " : jarak = " + dist[v]
                        + ", jalur = " + reconstructPath(v, parent));
            }
        }
    }

    private String reconstructPath(int target, int[] parent) {
        List<Integer> path = new ArrayList<>();
        for (int v = target; v != -1; v = parent[v]) {
            path.add(v);
        }
        Collections.reverse(path);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(path.get(i));
        }
        return sb.toString();
    }

    /**
     * Mencari Minimum Spanning Tree (MST) pada graph tak-berarah berbobot menggunakan
     * algoritma Prim (tanpa mencetak ke layar).
     *
     * @return daftar sisi ({@link Edge}) pembentuk MST
     * @throws UnsupportedOperationException jika graph bersifat berarah (directed)
     */
    @Override
    public List<Edge> primMST() {
        return primMST(false);
    }

    /**
     * Mencari Minimum Spanning Tree (MST) pada graph tak-berarah berbobot menggunakan
     * algoritma Prim dengan opsi pencetakan daftar sisi dan total bobot minimum.
     *
     * @param print {@code true} untuk mencetak sisi MST dan total bobot ke keluaran standar
     * @return daftar sisi ({@link Edge}) pembentuk MST (atau Minimum Spanning Forest jika graph tidak terhubung)
     * @throws UnsupportedOperationException jika graph bersifat berarah (directed)
     */
    public List<Edge> primMST(boolean print) {
        requireUndirected("Prim MST");

        List<Edge> mst = new ArrayList<>();
        if (this.vertices == 0) {
            if (print) {
                printMST("Prim MST", mst);
            }
            return mst;
        }

        boolean[] inMST = new boolean[this.vertices];
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        for (int start = 0; start < this.vertices; start++) {
            if (inMST[start]) {
                continue;
            }
            inMST[start] = true;
            for (Edge edge : this.adjacencyList.get(start)) {
                if (!inMST[edge.getDest()]) {
                    pq.offer(edge);
                }
            }

            while (!pq.isEmpty()) {
                Edge current = pq.poll();
                int next = current.getDest();
                if (inMST[next]) {
                    continue;
                }
                inMST[next] = true;
                mst.add(current);

                for (Edge neighborEdge : this.adjacencyList.get(next)) {
                    if (!inMST[neighborEdge.getDest()]) {
                        pq.offer(neighborEdge);
                    }
                }
            }
        }

        if (print) {
            printMST("Prim MST", mst);
        }

        return mst;
    }

    /**
     * Mencari Minimum Spanning Tree (MST) pada graph tak-berarah berbobot menggunakan
     * algoritma Kruskal dengan Union-Find (tanpa mencetak ke layar).
     *
     * @return daftar sisi ({@link Edge}) pembentuk MST
     * @throws UnsupportedOperationException jika graph bersifat berarah (directed)
     */
    @Override
    public List<Edge> kruskalMST() {
        return kruskalMST(false);
    }

    /**
     * Mencari Minimum Spanning Tree (MST) pada graph tak-berarah berbobot menggunakan
     * algoritma Kruskal dengan Union-Find serta opsi pencetakan daftar sisi dan total bobot minimum.
     *
     * @param print {@code true} untuk mencetak sisi MST dan total bobot ke keluaran standar
     * @return daftar sisi ({@link Edge}) pembentuk MST (atau Minimum Spanning Forest jika graph tidak terhubung)
     * @throws UnsupportedOperationException jika graph bersifat berarah (directed)
     */
    public List<Edge> kruskalMST(boolean print) {
        requireUndirected("Kruskal MST");

        List<Edge> mst = new ArrayList<>();
        if (this.vertices == 0 || this.edgeList.isEmpty()) {
            if (print) {
                printMST("Kruskal MST", mst);
            }
            return mst;
        }

        List<Edge> sortedEdges = new ArrayList<>(this.edgeList);
        Collections.sort(sortedEdges);

        UnionFind uf = new UnionFind(this.vertices);
        for (Edge edge : sortedEdges) {
            if (uf.union(edge.getSrc(), edge.getDest())) {
                mst.add(edge);
                if (mst.size() == this.vertices - 1) {
                    break;
                }
            }
        }

        if (print) {
            printMST("Kruskal MST", mst);
        }

        return mst;
    }

    private void printMST(String label, List<Edge> mst) {
        System.out.println(label + ":");
        for (Edge edge : mst) {
            System.out.println("  " + edge);
        }
        System.out.println("  Total bobot MST = " + getTotalWeight(mst));
    }

    private void printOrder(String label, List<Integer> order) {
        System.out.print(label + ": ");
        for (int i = 0; i < order.size(); i++) {
            if (i > 0) {
                System.out.print(" -> ");
            }
            System.out.print(order.get(i));
        }
        System.out.println();
    }

    /**
     * Menampilkan representasi Adjacency List graph beserta bobot tiap sisi ke keluaran standar.
     */
    @Override
    public void display() {
        for (int i = 0; i < this.vertices; i++) {
            System.out.print(i + " -> [");
            List<Edge> edges = this.adjacencyList.get(i);
            for (int j = 0; j < edges.size(); j++) {
                if (j > 0) {
                    System.out.print(", ");
                }
                Edge e = edges.get(j);
                System.out.print(e.getDest() + "(w=" + e.getWeight() + ")");
            }
            System.out.println("]");
        }
    }
}
