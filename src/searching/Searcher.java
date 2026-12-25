package searching;

import linkedlist.SinglyLinkedList;

/**
 * Interface kontrak untuk algoritma pencarian (searching) pada array integer dan {@link SinglyLinkedList}.
 */
public interface Searcher {
    /**
     * Mencari nilai target di dalam array integer.
     *
     * @param data   array integer sumber
     * @param target nilai yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan atau array null/kosong
     */
    int search(int[] data, int target);

    /**
     * Mencari nilai target di dalam {@link SinglyLinkedList}.
     *
     * @param list   linked list sumber berisi angka
     * @param target nilai yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan atau list null/kosong
     */
    int search(SinglyLinkedList list, int target);
}
