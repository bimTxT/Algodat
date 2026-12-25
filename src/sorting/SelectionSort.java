package sorting;

import linkedlist.Entity;
import linkedlist.Node;
import linkedlist.SinglyLinkedList;

/**
 * Implementasi algoritma Selection Sort pada {@link SinglyLinkedList}.
 */
public class SelectionSort implements Sorter {
    private SinglyLinkedList list;
    private boolean verbose;

    /**
     * Membuat instance {@code SelectionSort} tanpa mencetak langkah iterasi (default {@code verbose = false}).
     *
     * @param list linked list yang akan diurutkan
     */
    public SelectionSort(SinglyLinkedList list) {
        this(list, false);
    }

    /**
     * Membuat instance {@code SelectionSort} dengan opsi pencetakan langkah tiap iterasi.
     *
     * @param list    linked list yang akan diurutkan
     * @param verbose {@code true} untuk mencetak kondisi list di tiap iterasi, {@code false} untuk diam
     */
    public SelectionSort(SinglyLinkedList list, boolean verbose) {
        this.list = list;
        this.verbose = verbose;
    }

    private int ambilNilai(Node n) {
        Object isi = n.getElemen();
        if (isi instanceof Entity) {
            isi = ((Entity) isi).bebas;
        }
        if (isi instanceof Number) {
            return ((Number) isi).intValue();
        }
        throw new IllegalStateException("Elemen list bukan angka yang valid: " + isi);
    }

    private boolean compare(Node a, Node b) {
        return ambilNilai(a) > ambilNilai(b);
    }

    private void tukar(Node a, Node b) {
        Object t = a.getElemen();
        a.setElemen(b.getElemen());
        b.setElemen(t);
    }

    /**
     * Mencetak kondisi list saat ini jika list tidak bernilai {@code null}.
     */
    public void cetak() {
        if (this.list != null) {
            this.list.display();
        }
    }

    /**
     * Mengurutkan {@link SinglyLinkedList} menggunakan algoritma Selection Sort secara menaik.
     * Aman terhadap list bernilai {@code null}, kosong, atau berelemen satu.
     */
    @Override
    public void sort() {
        if (this.list == null || this.list.kosong() || this.list.ukuran() <= 1) {
            return;
        }

        Node aktif = this.list.getHead();
        while (aktif != null && aktif.getNext() != null) {
            Node berjalan = aktif.getNext();
            Node terkecil = aktif;
            while (berjalan != null) {
                if (this.compare(terkecil, berjalan)) {
                    terkecil = berjalan;
                }
                berjalan = berjalan.getNext();
            }
            if (terkecil != aktif) {
                this.tukar(aktif, terkecil);
            }
            if (this.verbose) {
                this.cetak();
            }
            aktif = aktif.getNext();
        }
    }

    /**
     * Alias kompatibilitas lama yang memanggil {@link #sort()}.
     */
    public void selectionSort() {
        sort();
    }
}
