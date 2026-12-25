package linkedlist;

/**
 * Representasi satu simpul (node) dalam Singly Linked List.
 */
public class Node {
    /** Elemen data yang disimpan pada simpul ini. */
    public Object data;

    /** Referensi ke simpul berikutnya dalam list. */
    public Node next;

    /**
     * Membuat simpul kosong dengan {@code data} dan {@code next} bernilai {@code null}.
     */
    public Node() {
        this.data = null;
        this.next = null;
    }

    /**
     * Membuat simpul baru dengan data tertentu dan {@code next} bernilai {@code null}.
     *
     * @param data elemen data yang disimpan pada simpul
     */
    public Node(Object data) {
        this.data = data;
        this.next = null;
    }

    /**
     * Mengambil elemen data pada simpul ini.
     *
     * @return objek data simpul
     */
    public Object getElemen() {
        return this.data;
    }

    /**
     * Mengubah elemen data pada simpul ini.
     *
     * @param data objek data baru
     */
    public void setElemen(Object data) {
        this.data = data;
    }

    /**
     * Mengambil referensi simpul berikutnya.
     *
     * @return simpul berikutnya, atau {@code null} jika ini adalah simpul terakhir
     */
    public Node getNext() {
        return this.next;
    }

    /**
     * Menetapkan referensi simpul berikutnya.
     *
     * @param next simpul berikutnya
     */
    public void setNext(Node next) {
        this.next = next;
    }
}
