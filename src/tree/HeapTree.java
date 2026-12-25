package tree;

import java.util.Arrays;

/**
 * Implementasi struktur data Max-Heap Tree berbasis array integer.
 * Mendukung operasi penyisipan, ekstraksi nilai maksimum, serta 4 jenis traversal.
 */
public class HeapTree {
    private int[] heap;
    private int ukuran;
    private int kapasitas;

    /**
     * Membuat {@code HeapTree} kosong dengan kapasitas maksimum tertentu.
     *
     * @param kapasitas jumlah elemen maksimum yang dapat ditampung (harus positif)
     * @throws IllegalArgumentException jika {@code kapasitas <= 0}
     */
    public HeapTree(int kapasitas) {
        if (kapasitas <= 0) {
            throw new IllegalArgumentException("Kapasitas heap harus lebih besar dari 0.");
        }
        this.kapasitas = kapasitas;
        this.heap = new int[kapasitas];
        this.ukuran = 0;
    }

    /**
     * Mengembalikan jumlah elemen saat ini di dalam heap.
     *
     * @return ukuran heap
     */
    public int getUkuran() {
        return this.ukuran;
    }

    /**
     * Alias bahasa Inggris untuk {@link #getUkuran()}.
     *
     * @return ukuran heap
     */
    public int size() {
        return this.ukuran;
    }

    /**
     * Mengembalikan kapasitas maksimum heap.
     *
     * @return kapasitas maksimum
     */
    public int getKapasitas() {
        return this.kapasitas;
    }

    /**
     * Memeriksa apakah heap dalam keadaan kosong.
     *
     * @return {@code true} jika kosong, {@code false} jika ada elemen
     */
    public boolean isEmpty() {
        return this.ukuran == 0;
    }

    /**
     * Memeriksa apakah heap sudah penuh mencapai kapasitas maksimum.
     *
     * @return {@code true} jika penuh, {@code false} jika masih tersedia ruang
     */
    public boolean isFull() {
        return this.ukuran == this.kapasitas;
    }

    /**
     * Mengambil nilai elemen pada indeks array internal heap.
     *
     * @param index indeks elemen (berbasis 0 hingga {@code ukuran - 1})
     * @return nilai integer pada indeks tersebut
     * @throws IndexOutOfBoundsException jika indeks di luar rentang elemen aktif
     */
    public int getElement(int index) {
        if (index < 0 || index >= this.ukuran) {
            throw new IndexOutOfBoundsException("Indeks heap di luar jangkauan: " + index);
        }
        return this.heap[index];
    }

    /**
     * Mengembalikan salinan array berisi seluruh elemen aktif di dalam heap.
     *
     * @return array integer dengan panjang {@code ukuran}
     */
    public int[] toArray() {
        return Arrays.copyOf(this.heap, this.ukuran);
    }

    /**
     * Melihat nilai maksimum (akar heap) tanpa menghapusnya.
     *
     * @return nilai maksimum di akar heap, atau {@code -1} jika heap kosong
     */
    public int peekMax() {
        if (this.ukuran == 0) {
            return -1;
        }
        return this.heap[0];
    }

    /**
     * Menyisipkan nilai integer baru ke dalam Max-Heap.
     * Diabaikan jika kapasitas heap sudah penuh.
     *
     * @param nilai nilai yang akan disisipkan
     */
    public void insert(int nilai) {
        if (isFull()) {
            return;
        }
        this.heap[this.ukuran] = nilai;
        this.ukuran++;
        geserAtas(this.ukuran - 1);
    }

    private void geserAtas(int idx) {
        while (idx > 0) {
            int induk = (idx - 1) / 2;
            if (this.heap[idx] <= this.heap[induk]) {
                break;
            }
            tukar(idx, induk);
            idx = induk;
        }
    }

    /**
     * Mengambil dan menghapus nilai maksimum (akar) dari Max-Heap.
     *
     * @return nilai maksimum, atau {@code -1} jika heap kosong
     */
    public int extractMax() {
        if (this.ukuran == 0) {
            return -1;
        }
        int akar = this.heap[0];
        this.heap[0] = this.heap[this.ukuran - 1];
        this.ukuran--;
        if (this.ukuran > 0) {
            geserBawah(0);
        }
        return akar;
    }

    private void geserBawah(int idx) {
        int terbesar = idx;
        int kiri = 2 * idx + 1;
        int kanan = 2 * idx + 2;
        if (kiri < this.ukuran && this.heap[kiri] > this.heap[terbesar]) {
            terbesar = kiri;
        }
        if (kanan < this.ukuran && this.heap[kanan] > this.heap[terbesar]) {
            terbesar = kanan;
        }
        if (terbesar != idx) {
            tukar(idx, terbesar);
            geserBawah(terbesar);
        }
    }

    private void tukar(int a, int b) {
        int temp = this.heap[a];
        this.heap[a] = this.heap[b];
        this.heap[b] = temp;
    }

    /**
     * Melakukan traversal Pre-Order mulai dari indeks {@code idx} dan mencetak ke keluaran standar.
     *
     * @param idx indeks awal (biasanya {@code 0})
     */
    public void preOrder(int idx) {
        if (idx < 0 || idx >= this.ukuran) {
            return;
        }
        System.out.print(this.heap[idx] + " ");
        preOrder(2 * idx + 1);
        preOrder(2 * idx + 2);
    }

    /**
     * Melakukan traversal Post-Order mulai dari indeks {@code idx} dan mencetak ke keluaran standar.
     *
     * @param idx indeks awal (biasanya {@code 0})
     */
    public void postOrder(int idx) {
        if (idx < 0 || idx >= this.ukuran) {
            return;
        }
        postOrder(2 * idx + 1);
        postOrder(2 * idx + 2);
        System.out.print(this.heap[idx] + " ");
    }

    /**
     * Melakukan traversal In-Order mulai dari indeks {@code idx} dan mencetak ke keluaran standar.
     *
     * @param idx indeks awal (biasanya {@code 0})
     */
    public void inOrder(int idx) {
        if (idx < 0 || idx >= this.ukuran) {
            return;
        }
        inOrder(2 * idx + 1);
        System.out.print(this.heap[idx] + " ");
        inOrder(2 * idx + 2);
    }

    /**
     * Melakukan traversal Level-Order (BFS) dan mencetak seluruh elemen heap ke keluaran standar.
     */
    public void levelOrder() {
        for (int i = 0; i < this.ukuran; i++) {
            System.out.print(this.heap[i] + " ");
        }
    }
}
