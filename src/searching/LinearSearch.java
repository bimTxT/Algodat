package searching;

import linkedlist.Entity;
import linkedlist.Node;
import linkedlist.SinglyLinkedList;

/**
 * Implementasi algoritma Linear Search (pencarian berurutan) dengan kompleksitas waktu O(n).
 * Tidak mensyaratkan data dalam keadaan terurut.
 */
public class LinearSearch implements Searcher {

    /**
     * Membuat instance baru {@code LinearSearch}.
     */
    public LinearSearch() {
    }

    /**
     * Mencari {@code target} secara berurutan di dalam array integer.
     *
     * @param data   array integer sumber
     * @param target nilai yang dicari
     * @return indeks kemunculan pertama jika ditemukan, atau {@code -1} jika tidak ditemukan
     */
    @Override
    public int search(int[] data, int target) {
        if (data == null || data.length == 0) {
            return -1;
        }
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Mencari {@code target} secara berurutan di dalam {@link SinglyLinkedList}.
     * Mendukung elemen yang dibungkus {@link Entity} maupun nilai angka langsung.
     *
     * @param list   linked list sumber
     * @param target nilai integer yang dicari
     * @return indeks simpul jika ditemukan, atau {@code -1} jika tidak ditemukan
     */
    @Override
    public int search(SinglyLinkedList list, int target) {
        if (list == null || list.kosong()) {
            return -1;
        }
        Node current = list.getHead();
        int index = 0;
        while (current != null) {
            Object val = current.getElemen();
            if (val instanceof Entity) {
                val = ((Entity) val).bebas;
            }
            if (val instanceof Number && ((Number) val).intValue() == target) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }
}
