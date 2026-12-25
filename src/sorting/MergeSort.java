package sorting;

import linkedlist.SinglyLinkedList;

/**
 * Implementasi algoritma Merge Sort (Divide and Conquer) pada {@link SinglyLinkedList}.
 */
public class MergeSort implements Sorter {
    private SinglyLinkedList list;
    private boolean verbose;

    /**
     * Membuat instance {@code MergeSort} tanpa mencetak langkah iterasi (default {@code verbose = false}).
     *
     * @param list linked list yang akan diurutkan
     */
    public MergeSort(SinglyLinkedList list) {
        this(list, false);
    }

    /**
     * Membuat instance {@code MergeSort} dengan opsi pencetakan langkah.
     *
     * @param list    linked list yang akan diurutkan
     * @param verbose {@code true} untuk mencetak kondisi list setelah tahap penggabungan, {@code false} untuk diam
     */
    public MergeSort(SinglyLinkedList list, boolean verbose) {
        this.list = list;
        this.verbose = verbose;
    }

    /**
     * Mengurutkan {@link SinglyLinkedList} menggunakan algoritma Merge Sort secara menaik.
     * Aman terhadap list bernilai {@code null}, kosong, atau berelemen satu.
     */
    @Override
    public void sort() {
        if (this.list == null || this.list.kosong() || this.list.ukuran() <= 1) {
            return;
        }

        int[] array = this.list.toArray();
        mergeSort(array, 0, array.length - 1);
        this.list.fromArray(array);
        if (this.verbose) {
            this.list.display();
        }
    }

    /**
     * Prosedur rekursif Merge Sort pada rentang indeks {@code [left, right]}.
     *
     * @param array array integer yang diurutkan
     * @param left  batas indeks kiri
     * @param right batas indeks kanan
     */
    public void mergeSort(int[] array, int left, int right) {
        if (array == null || left >= right) {
            return;
        }
        int middle = left + (right - left) / 2;

        mergeSort(array, left, middle);
        mergeSort(array, middle + 1, right);
        merge(array, left, middle, right);

        if (this.verbose) {
            this.list.fromArray(array);
            this.list.display();
        }
    }

    /**
     * Menggabungkan dua subarray terurut {@code [left, middle]} dan {@code [middle+1, right]}.
     *
     * @param array  array integer yang diproses
     * @param left   indeks awal subarray kiri
     * @param middle indeks akhir subarray kiri
     * @param right  indeks akhir subarray kanan
     */
    public void merge(int[] array, int left, int middle, int right) {
        int n1 = middle - left + 1;
        int n2 = right - middle;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        for (int i = 0; i < n1; ++i) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            rightArray[j] = array[middle + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            array[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }
}
