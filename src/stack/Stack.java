package stack;

/**
 * Implementasi struktur data Stack (LIFO) berbasis linked node yang mengimplementasikan {@link StackADT}.
 */
public class Stack implements StackADT {

    /**
     * Simpul internal untuk menyimpan elemen di dalam stack.
     */
    private static class ListNode {
        Object data;
        ListNode next;

        ListNode(Object data) {
            this.data = data;
            this.next = null;
        }
    }

    private ListNode top;
    private int count;

    /**
     * Membuat stack baru dalam keadaan kosong.
     */
    public Stack() {
        this.top = null;
        this.count = 0;
    }

    /**
     * Menambahkan elemen baru ke puncak stack.
     *
     * @param item elemen yang akan dimasukkan
     */
    @Override
    public void push(Object item) {
        ListNode baru = new ListNode(item);
        baru.next = this.top;
        this.top = baru;
        this.count++;
    }

    /**
     * Mengambil sekaligus menghapus elemen di puncak stack.
     *
     * @return elemen di puncak stack, atau {@code null} jika stack kosong
     */
    @Override
    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        Object data = this.top.data;
        this.top = this.top.next;
        this.count--;
        return data;
    }

    /**
     * Melihat elemen di puncak stack tanpa menghapusnya.
     *
     * @return elemen di puncak stack, atau {@code null} jika stack kosong
     */
    @Override
    public Object top() {
        if (isEmpty()) {
            return null;
        }
        return this.top.data;
    }

    /**
     * Memeriksa apakah stack sedang kosong.
     *
     * @return {@code true} jika kosong, {@code false} jika tidak
     */
    @Override
    public boolean isEmpty() {
        return this.top == null;
    }

    /**
     * Mengembalikan jumlah elemen di dalam stack.
     *
     * @return jumlah elemen saat ini
     */
    @Override
    public int size() {
        return this.count;
    }
}
