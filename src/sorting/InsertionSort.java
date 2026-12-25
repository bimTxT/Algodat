package sorting;

import linkedlist.Entity;
import linkedlist.Node;
import linkedlist.SinglyLinkedList;

/**
 * Implementasi algoritma Insertion Sort pada {@link SinglyLinkedList}.
 */
public class InsertionSort implements Sorter {
    private SinglyLinkedList list;
    private boolean verbose;

    /**
     * Membuat instance {@code InsertionSort} tanpa mencetak langkah iterasi (default {@code verbose = false}).
     *
     * @param list linked list yang akan diurutkan
     */
    public InsertionSort(SinglyLinkedList list) {
        this(list, false);
    }

    /**
     * Membuat instance {@code InsertionSort} dengan opsi pencetakan langkah tiap iterasi.
     *
     * @param list    linked list yang akan diurutkan
     * @param verbose {@code true} untuk mencetak kondisi list di tiap iterasi, {@code false} untuk diam
     */
    public InsertionSort(SinglyLinkedList list, boolean verbose) {
        this.list = list;
        this.verbose = verbose;
    }

    /**
     * Mengganti referensi list yang akan diurutkan.
     *
     * @param list linked list baru
     */
    public void setList(SinglyLinkedList list) {
        this.list = list;
    }

    private int ambilNilai(Node n) {
        Object isi = n.getElemen();
        if (isi instanceof Entity) {
            isi = ((Entity) isi).bebas;
        }
        if (isi instanceof Number) {
            return ((Number) isi).intValue();
        }
        throw new IllegalStateException("Elemen list bukan angka yang valid: " + isi);
    }

    private boolean compare(Node a, Node b) {
        return ambilNilai(a) > ambilNilai(b);
    }

    /**
     * Mencetak isi list yang diberikan jika tidak bernilai {@code null}.
     *
     * @param l linked list yang akan dicetak
     */
    public void cetak(SinglyLinkedList l) {
        if (l != null) {
            l.display();
        }
    }

    private SinglyLinkedList insertToNewList(SinglyLinkedList l, Node newNode) {
        if (l.kosong()) {
            l.add(newNode);
            return l;
        }
        Node eval = l.getHead();
        if (this.compare(eval, newNode)) {
            newNode.setNext(eval);
            l.setHead(newNode);
        } else {
            boolean belumDisisipkan = true;
            while (eval.getNext() != null && belumDisisipkan) {
                Node eval2 = eval.getNext();
                if (this.compare(eval2, newNode)) {
                    newNode.setNext(eval2);
                    eval.setNext(newNode);
                    belumDisisipkan = false;
                } else {
                    eval = eval2;
                }
            }
            if (belumDisisipkan) {
                eval.setNext(newNode);
            }
        }
        return l;
    }

    /**
     * Mengurutkan {@link SinglyLinkedList} menggunakan algoritma Insertion Sort secara menaik.
     * Aman terhadap list bernilai {@code null}, kosong, atau berelemen satu.
     * Head pada referensi {@code list} asal ikut diperbarui agar tetap terurut di tempat.
     */
    @Override
    public void sort() {
        if (this.list == null || this.list.kosong() || this.list.ukuran() <= 1) {
            return;
        }

        SinglyLinkedList temp = new SinglyLinkedList();
        Node current = this.list.getHead();
        while (current != null) {
            Node t = new Node(current.getElemen());
            temp = this.insertToNewList(temp, t);
            if (this.verbose) {
                this.cetak(temp);
            }
            current = current.getNext();
        }
        this.list.setHead(temp.getHead());
    }

    /**
     * Alias kompatibilitas lama yang memanggil {@link #sort()} dan mengembalikan list terurut.
     *
     * @return {@link SinglyLinkedList} yang sudah terurut, atau {@code null} jika list awal {@code null}
     */
    public SinglyLinkedList insertionSort() {
        sort();
        return this.list;
    }
}
