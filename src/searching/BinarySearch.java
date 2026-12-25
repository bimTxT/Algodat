package searching;

import linkedlist.SinglyLinkedList;

/**
 * Implementasi algoritma Binary Search (iteratif dan rekursif) dengan kompleksitas waktu O(log n).
 * <p><strong>Prasyarat:</strong> Data masukan harus sudah terurut secara menaik (ascending).</p>
 */
public class BinarySearch implements Searcher {

    /**
     * Membuat instance baru {@code BinarySearch}.
     */
    public BinarySearch() {
    }

    /**
     * Mencari {@code target} di dalam array integer terurut menggunakan pendekatan iteratif.
     *
     * @param data   array integer yang sudah terurut menaik
     * @param target nilai yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan atau array null/kosong
     */
    @Override
    public int search(int[] data, int target) {
        if (data == null || data.length == 0) {
            return -1;
        }
        int low = 0;
        int high = data.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (data[mid] == target) {
                return mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Mencari {@code target} di dalam {@link SinglyLinkedList} terurut dengan mengonversinya ke array terlebih dahulu.
     *
     * @param list   linked list yang sudah terurut menaik
     * @param target nilai yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan atau list null/kosong
     */
    @Override
    public int search(SinglyLinkedList list, int target) {
        if (list == null || list.kosong()) {
            return -1;
        }
        return search(list.toArray(), target);
    }

    /**
     * Mencari {@code target} di dalam array integer terurut menggunakan pendekatan rekursif.
     *
     * @param data   array integer yang sudah terurut menaik
     * @param target nilai yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan atau array null/kosong
     */
    public int searchRecursive(int[] data, int target) {
        if (data == null || data.length == 0) {
            return -1;
        }
        return searchRecursive(data, target, 0, data.length - 1);
    }

    /**
     * Mencari {@code target} secara rekursif pada rentang indeks {@code [low, high]}.
     *
     * @param data   array integer yang sudah terurut menaik
     * @param target nilai yang dicari
     * @param low    indeks batas bawah
     * @param high   indeks batas atas
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan
     */
    public int searchRecursive(int[] data, int target, int low, int high) {
        if (data == null || low > high || low < 0 || high >= data.length) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (data[mid] == target) {
            return mid;
        } else if (data[mid] < target) {
            return searchRecursive(data, target, mid + 1, high);
        } else {
            return searchRecursive(data, target, low, mid - 1);
        }
    }
}
