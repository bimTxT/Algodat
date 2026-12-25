package sorting;

import linkedlist.SinglyLinkedList;

/**
 * Implementasi algoritma Quick Sort (skema partisi Lomuto) pada {@link SinglyLinkedList}.
 */
public class QuickSort implements Sorter {
    private SinglyLinkedList list;
    private boolean verbose;

    /**
     * Membuat instance {@code QuickSort} tanpa mencetak langkah iterasi (default {@code verbose = false}).
     *
     * @param list linked list yang akan diurutkan
     */
    public QuickSort(SinglyLinkedList list) {
        this(list, false);
    }

    /**
     * Membuat instance {@code QuickSort} dengan opsi pencetakan langkah.
     *
     * @param list    linked list yang akan diurutkan
     * @param verbose {@code true} untuk mencetak kondisi list setelah tiap partisi, {@code false} untuk diam
     */
    public QuickSort(SinglyLinkedList list, boolean verbose) {
        this.list = list;
        this.verbose = verbose;
    }

    /**
     * Mengurutkan {@link SinglyLinkedList} menggunakan algoritma Quick Sort secara menaik.
     * Aman terhadap list bernilai {@code null}, kosong, atau berelemen satu.
     */
    @Override
    public void sort() {
        if (this.list == null || this.list.kosong() || this.list.ukuran() <= 1) {
            return;
        }

        int[] array = this.list.toArray();
        quickSort(array, 0, array.length - 1);
        this.list.fromArray(array);
        if (this.verbose) {
            this.list.display();
        }
    }

    /**
     * Prosedur rekursif Quick Sort pada rentang indeks {@code [low, high]}.
     *
     * @param array array integer yang diurutkan
     * @param low   indeks batas bawah
     * @param high  indeks batas atas
     */
    public void quickSort(int[] array, int low, int high) {
        if (array == null || low >= high) {
            return;
        }
        int pi = partition(array, low, high);

        if (this.verbose) {
            this.list.fromArray(array);
            this.list.display();
        }

        quickSort(array, low, pi - 1);
        quickSort(array, pi + 1, high);
    }

    /**
     * Membagi array berdasarkan elemen pivot terakhir ({@code array[high]}).
     *
     * @param array array integer yang dipartisi
     * @param low   indeks awal partisi
     * @param high  indeks akhir partisi (sekaligus posisi pivot)
     * @return posisi akhir pivot setelah partisi
     */
    public int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }
}
