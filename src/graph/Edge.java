package graph;

import java.util.Objects;

/**
 * Representasi sisi (edge) berbobot pada struktur data {@link Graph}.
 * Mengimplementasikan {@link Comparable} berdasarkan bobot ({@code weight}) secara menaik
 * sehingga dapat langsung digunakan oleh algoritma Prim dan Kruskal.
 */
public class Edge implements Comparable<Edge> {
    /** Indeks simpul sumber (asal). */
    public final int src;

    /** Indeks simpul tujuan. */
    public final int dest;

    /** Bobot (jarak/biaya) pada sisi ini. */
    public final int weight;

    /**
     * Membuat sisi baru dengan bobot default bernilai {@code 1}.
     *
     * @param src  indeks simpul sumber
     * @param dest indeks simpul tujuan
     */
    public Edge(int src, int dest) {
        this(src, dest, 1);
    }

    /**
     * Membuat sisi baru dengan bobot tertentu.
     *
     * @param src    indeks simpul sumber
     * @param dest   indeks simpul tujuan
     * @param weight bobot sisi
     */
    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    /**
     * Mengambil indeks simpul sumber.
     *
     * @return simpul sumber
     */
    public int getSrc() {
        return this.src;
    }

    /**
     * Mengambil indeks simpul tujuan.
     *
     * @return simpul tujuan
     */
    public int getDest() {
        return this.dest;
    }

    /**
     * Mengambil bobot sisi.
     *
     * @return bobot sisi
     */
    public int getWeight() {
        return this.weight;
    }

    /**
     * Membandingkan bobot sisi ini dengan sisi lain secara menaik (ascending).
     *
     * @param other sisi pembanding
     * @return nilai negatif jika lebih kecil, {@code 0} jika sama, positif jika lebih besar
     */
    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }

    /**
     * Memeriksa kesamaan dua objek sisi berdasarkan {@code src}, {@code dest}, dan {@code weight}.
     *
     * @param obj objek pembanding
     * @return {@code true} jika identik, {@code false} jika berbeda
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Edge)) {
            return false;
        }
        Edge other = (Edge) obj;
        return this.src == other.src && this.dest == other.dest && this.weight == other.weight;
    }

    /**
     * Menghasilkan kode hash sisi berdasarkan {@code src}, {@code dest}, dan {@code weight}.
     *
     * @return nilai hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.src, this.dest, this.weight);
    }

    /**
     * Mengembalikan representasi string sisi dalam format {@code src - dest (w=weight)}.
     *
     * @return string deskripsi sisi
     */
    @Override
    public String toString() {
        return this.src + " - " + this.dest + " (w=" + this.weight + ")";
    }
}
