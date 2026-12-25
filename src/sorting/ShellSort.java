package sorting;

import linkedlist.SinglyLinkedList;

/**
 * Implementasi murni algoritma Shell Sort (Gapped Insertion Sort hingga {@code gap == 1})
 * pada {@link SinglyLinkedList}.
 */
public class ShellSort implements Sorter {
    private SinglyLinkedList list;
    private boolean verbose;

    /**
     * Membuat instance {@code ShellSort} tanpa mencetak langkah iterasi (default {@code verbose = false}).
     *
     * @param list linked list yang akan diurutkan
     */
    public ShellSort(SinglyLinkedList list) {
        this(list, false);
    }

    /**
     * Membuat instance {@code ShellSort} dengan opsi pencetakan langkah tiap perubahan gap.
     *
     * @param list    linked list yang akan diurutkan
     * @param verbose {@code true} untuk mencetak kondisi list di tiap tahap gap, {@code false} untuk diam
     */
    public ShellSort(SinglyLinkedList list, boolean verbose) {
        this.list = list;
        this.verbose = verbose;
    }

    /**
     * Mengurutkan {@link SinglyLinkedList} secara menaik menggunakan algoritma murni
     * Gapped Insertion Sort dengan pengecilan gap {@code n/2, n/4, ..., 1}.
     * Aman terhadap list bernilai {@code null}, kosong, atau berelemen satu.
     */
    @Override
    public void sort() {
        if (this.list == null || this.list.kosong() || this.list.ukuran() <= 1) {
            return;
        }

        int[] arr = this.list.toArray();
        int n = arr.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            if (this.verbose) {
                this.list.fromArray(arr);
                this.list.display();
            }
        }

        this.list.fromArray(arr);
    }

    /**
     * Alias kompatibilitas lama yang memanggil {@link #sort()}.
     */
    public void shellSort() {
        sort();
    }
}
