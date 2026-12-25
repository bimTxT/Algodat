package queue;

/**
 * Implementasi generik struktur data Queue (FIFO) berbasis linked node ({@link QueueNode}).
 * Menyediakan method standar {@link QueueADT} sekaligus method alias kompatibilitas versi lama.
 *
 * @param <T> tipe elemen yang disimpan dalam queue
 */
public class MyQueue<T> implements QueueADT<T> {
    private QueueNode<T> head;
    private QueueNode<T> tail;
    private int count;

    /**
     * Membuat queue baru dalam keadaan kosong.
     */
    public MyQueue() {
        this.head = null;
        this.tail = null;
        this.count = 0;
    }

    /**
     * Menambahkan elemen baru ke bagian belakang (tail) queue.
     *
     * @param item elemen yang akan ditambahkan
     */
    @Override
    public void enqueue(T item) {
        QueueNode<T> node = new QueueNode<>(item);
        if (isEmpty()) {
            this.head = node;
            this.tail = node;
        } else {
            this.tail.setNext(node);
            this.tail = node;
        }
        this.count++;
    }

    /**
     * Menghapus dan mengembalikan elemen paling depan (head) queue.
     *
     * @return elemen terdepan, atau {@code null} jika queue kosong
     */
    @Override
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T data = this.head.getData();
        this.head = this.head.getNext();
        if (this.head == null) {
            this.tail = null;
        }
        this.count--;
        return data;
    }

    /**
     * Melihat elemen paling depan (head) queue tanpa menghapusnya.
     *
     * @return elemen terdepan, atau {@code null} jika queue kosong
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return this.head.getData();
    }

    /**
     * Memeriksa apakah queue dalam keadaan kosong.
     *
     * @return {@code true} jika kosong, {@code false} jika terdapat elemen
     */
    @Override
    public boolean isEmpty() {
        return this.head == null;
    }

    /**
     * Mengembalikan jumlah elemen di dalam queue saat ini.
     *
     * @return jumlah elemen queue
     */
    @Override
    public int size() {
        return this.count;
    }

    /**
     * Alias kompatibilitas untuk {@link #enqueue(Object)}.
     *
     * @param x elemen yang akan ditambahkan
     */
    public void addData(T x) {
        enqueue(x);
    }

    /**
     * Alias kompatibilitas untuk {@link #dequeue()}.
     *
     * @return elemen terdepan yang dihapus, atau {@code null} jika queue kosong
     */
    public T removeData() {
        return dequeue();
    }

    /**
     * Alias kompatibilitas untuk {@link #peek()}.
     *
     * @return elemen terdepan tanpa menghapusnya, atau {@code null} jika queue kosong
     */
    public T getFront() {
        return peek();
    }

    /**
     * Alias kompatibilitas untuk {@link #isEmpty()}.
     *
     * @return {@code true} jika kosong, {@code false} jika tidak
     */
    public boolean checkEmpty() {
        return isEmpty();
    }

    /**
     * Menampilkan isi queue dari depan ke belakang ke keluaran standar.
     */
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue still empty");
            return;
        }
        QueueNode<T> temp = this.head;
        System.out.print("fill queue: ");
        while (temp != null) {
            System.out.print(temp.getData() + " -> ");
            temp = temp.getNext();
        }
        System.out.println("null");
    }
}
