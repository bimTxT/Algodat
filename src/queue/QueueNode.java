package queue;

/**
 * Representasi satu simpul (node) generik untuk struktur data {@link MyQueue}.
 *
 * @param <T> tipe data yang disimpan dalam simpul
 */
public class QueueNode<T> {
    private T data;
    private QueueNode<T> next;

    /**
     * Membuat simpul queue baru dengan nilai data tertentu.
     *
     * @param data data yang disimpan dalam simpul
     */
    public QueueNode(T data) {
        this.data = data;
        this.next = null;
    }

    /**
     * Mengambil data pada simpul ini.
     *
     * @return nilai data
     */
    public T getData() {
        return this.data;
    }

    /**
     * Mengubah data pada simpul ini.
     *
     * @param data nilai data baru
     */
    public void setData(T data) {
        this.data = data;
    }

    /**
     * Mengambil simpul berikutnya dalam antrean.
     *
     * @return simpul berikutnya, atau {@code null} jika tidak ada
     */
    public QueueNode<T> getNext() {
        return this.next;
    }

    /**
     * Menetapkan simpul berikutnya dalam antrean.
     *
     * @param next simpul berikutnya
     */
    public void setNext(QueueNode<T> next) {
        this.next = next;
    }
}
