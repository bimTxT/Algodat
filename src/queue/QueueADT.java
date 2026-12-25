package queue;

/**
 * Interface generik Abstract Data Type (ADT) untuk struktur data Queue (FIFO - First In, First Out).
 *
 * @param <T> tipe elemen yang disimpan dalam queue
 */
public interface QueueADT<T> {
    /**
     * Menambahkan elemen baru ke bagian belakang (rear) queue.
     *
     * @param item elemen yang akan ditambahkan
     */
    void enqueue(T item);

    /**
     * Menghapus dan mengembalikan elemen paling depan (front) queue.
     *
     * @return elemen di depan queue, atau {@code null} jika queue kosong
     */
    T dequeue();

    /**
     * Melihat elemen paling depan (front) queue tanpa menghapusnya.
     *
     * @return elemen di depan queue, atau {@code null} jika queue kosong
     */
    T peek();

    /**
     * Memeriksa apakah queue dalam keadaan kosong.
     *
     * @return {@code true} jika kosong, {@code false} jika tidak
     */
    boolean isEmpty();

    /**
     * Mengembalikan jumlah elemen yang saat ini tersimpan dalam queue.
     *
     * @return ukuran queue
     */
    int size();
}
