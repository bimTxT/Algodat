package linkedlist;

/**
 * Kelas abstrak dasar yang mendefinisikan kontrak operasi untuk struktur data List.
 */
public abstract class AbstractList {
    /** Simpul kepala (pertama) dari list. */
    public Node head;

    /**
     * Konstruktor default untuk kelas turunan {@code AbstractList}.
     */
    protected AbstractList() {
    }

    /**
     * Menyisipkan elemen baru di awal list.
     *
     * @param data data yang akan disisipkan
     */
    public abstract void insertHead(Object data);

    /**
     * Menyisipkan elemen baru di akhir list.
     *
     * @param data data yang akan disisipkan
     */
    public abstract void insertTail(Object data);

    /**
     * Menyisipkan elemen baru pada indeks tertentu.
     *
     * @param index posisi penyisipan (berbasis 0)
     * @param data  data yang akan disisipkan
     */
    public abstract void insertIndex(int index, Object data);

    /**
     * Menghapus elemen pertama (head) dari list.
     */
    public abstract void deleteHead();

    /**
     * Menghapus elemen terakhir (tail) dari list.
     */
    public abstract void deleteTail();

    /**
     * Menghapus elemen pada indeks tertentu.
     *
     * @param index posisi elemen yang akan dihapus (berbasis 0)
     */
    public abstract void deleteIndex(int index);

    /**
     * Mencari posisi indeks dari elemen dengan nilai kunci tertentu.
     *
     * @param key nilai kunci yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan
     */
    public abstract int search(Object key);

    /**
     * Menampilkan seluruh elemen dalam list ke keluaran standar.
     */
    public abstract void display();
}
