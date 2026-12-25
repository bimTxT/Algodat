package graph;

import java.util.List;

/**
 * Interface Abstract Data Type (ADT) untuk struktur data Graph berbobot maupun tak-berbobot,
 * berarah (directed) maupun tak-berarah (undirected).
 */
public interface GraphADT {
    /**
     * Menambahkan sisi (edge) tak-berbobot (bobot default = {@code 1}).
     *
     * @param src  indeks simpul sumber
     * @param dest indeks simpul tujuan
     */
    void addEdge(int src, int dest);

    /**
     * Menambahkan sisi (edge) berbobot dari simpul sumber ke simpul tujuan.
     *
     * @param src    indeks simpul sumber
     * @param dest   indeks simpul tujuan
     * @param weight bobot sisi
     */
    void addEdge(int src, int dest, int weight);

    /**
     * Mengembalikan jumlah total simpul (vertex) pada graph.
     *
     * @return jumlah simpul
     */
    int getVertices();

    /**
     * Memeriksa apakah graph bersifat berarah (directed).
     *
     * @return {@code true} jika berarah, {@code false} jika tak berarah
     */
    boolean isDirected();

    /**
     * Melakukan traversal Breadth-First Search (BFS) dari simpul awal.
     *
     * @param startVertex indeks simpul awal
     * @return daftar urutan kunjungan simpul
     */
    List<Integer> bfs(int startVertex);

    /**
     * Melakukan traversal Depth-First Search (DFS) dari simpul awal.
     *
     * @param startVertex indeks simpul awal
     * @return daftar urutan kunjungan simpul
     */
    List<Integer> dfs(int startVertex);

    /**
     * Menghitung jarak terpendek dari {@code startVertex} ke seluruh simpul lain
     * menggunakan algoritma Dijkstra (khusus bobot non-negatif).
     *
     * @param startVertex indeks simpul awal
     * @return array jarak terpendek ({@link Integer#MAX_VALUE} jika simpul tidak terjangkau)
     */
    int[] dijkstra(int startVertex);

    /**
     * Mencari Minimum Spanning Tree (MST) pada graph tak-berarah berbobot
     * menggunakan algoritma Prim.
     *
     * @return daftar sisi ({@link Edge}) pembentuk MST
     */
    List<Edge> primMST();

    /**
     * Mencari Minimum Spanning Tree (MST) pada graph tak-berarah berbobot
     * menggunakan algoritma Kruskal dengan struktur Union-Find (Disjoint Set).
     *
     * @return daftar sisi ({@link Edge}) pembentuk MST
     */
    List<Edge> kruskalMST();

    /**
     * Menampilkan representasi adjacency list dari graph ke keluaran standar.
     */
    void display();
}
