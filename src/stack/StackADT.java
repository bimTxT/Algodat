package stack;

/**
 * Interface Abstract Data Type (ADT) untuk struktur data Stack (LIFO - Last In, First Out).
 */
public interface StackADT {
    /**
     * Menambahkan elemen ke puncak stack.
     *
     * @param item elemen yang akan dimasukkan
     */
    void push(Object item);

    /**
     * Mengambil dan menghapus elemen di puncak stack.
     *
     * @return elemen di puncak stack, atau {@code null} jika stack kosong
     */
    Object pop();

    /**
     * Melihat elemen di puncak stack tanpa menghapusnya.
     *
     * @return elemen di puncak stack, atau {@code null} jika stack kosong
     */
    Object top();

    /**
     * Memeriksa apakah stack kosong.
     *
     * @return {@code true} jika stack tidak memiliki elemen, {@code false} jika ada
     */
    boolean isEmpty();

    /**
     * Mengembalikan jumlah elemen saat ini di dalam stack.
     *
     * @return ukuran stack
     */
    int size();
}
