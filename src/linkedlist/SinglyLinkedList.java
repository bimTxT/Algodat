package linkedlist;

/**
 * Implementasi struktur data Singly Linked List yang mewarisi {@link AbstractList}.
 */
public class SinglyLinkedList extends AbstractList {

    /**
     * Membuat Singly Linked List kosong.
     */
    public SinglyLinkedList() {
        this.head = null;
    }

    /**
     * Mengambil simpul kepala (head) list.
     *
     * @return simpul head, atau {@code null} jika list kosong
     */
    public Node getHead() {
        return this.head;
    }

    /**
     * Menetapkan simpul kepala (head) list.
     *
     * @param head simpul head baru
     */
    public void setHead(Node head) {
        this.head = head;
    }

    /**
     * Memeriksa apakah list berada dalam keadaan kosong.
     *
     * @return {@code true} jika kosong, {@code false} jika memiliki minimal satu simpul
     */
    public boolean kosong() {
        return this.head == null;
    }

    /**
     * Menghitung jumlah simpul yang tersimpan dalam list.
     *
     * @return jumlah elemen dalam list
     */
    public int ukuran() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    /**
     * Menambahkan simpul baru ke bagian akhir list.
     * Diabaikan secara aman jika {@code newNode} bernilai {@code null}.
     *
     * @param newNode simpul yang akan ditambahkan
     */
    public void add(Node newNode) {
        if (newNode == null) {
            return;
        }
        newNode.next = null;
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    /**
     * Mengambil data pada indeks tertentu.
     *
     * @param index indeks elemen yang ingin diambil (berbasis 0)
     * @return data pada indeks tersebut, atau {@code null} jika indeks negatif atau di luar jangkauan
     */
    public Object get(int index) {
        if (index < 0 || head == null) {
            return null;
        }
        Node current = head;
        int i = 0;
        while (current != null) {
            if (i == index) {
                return current.data;
            }
            current = current.next;
            i++;
        }
        return null;
    }

    /**
     * Mengonversi seluruh elemen integer di dalam list menjadi array {@code int[]}.
     * Mendukung elemen bertipe {@link Entity} yang membungkus angka maupun angka langsung.
     *
     * @return array integer berisi seluruh elemen list secara berurutan
     * @throws IllegalStateException jika terdapat elemen {@code null} atau bukan bilangan bulat
     */
    public int[] toArray() {
        int n = ukuran();
        int[] arr = new int[n];
        Node current = head;
        int i = 0;
        while (current != null) {
            Object val = current.data;
            if (val instanceof Entity) {
                val = ((Entity) val).bebas;
            }
            if (val instanceof Number) {
                arr[i] = ((Number) val).intValue();
            } else {
                throw new IllegalStateException("Elemen pada indeks " + i + " bukan angka yang valid: " + val);
            }
            current = current.next;
            i++;
        }
        return arr;
    }

    /**
     * Mengisi ulang list menggunakan nilai-nilai dari array integer.
     * Isi list sebelumnya akan dikosongkan. Jika {@code arr} bernilai {@code null}, list menjadi kosong.
     *
     * @param arr array integer sumber
     */
    public void fromArray(int[] arr) {
        head = null;
        if (arr == null) {
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            insertTail(new Entity(arr[i]));
        }
    }

    /**
     * Menyisipkan elemen baru di awal (head) list.
     *
     * @param data data yang akan disisipkan
     */
    @Override
    public void insertHead(Object data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    /**
     * Menyisipkan elemen baru di akhir (tail) list.
     *
     * @param data data yang akan disisipkan
     */
    @Override
    public void insertTail(Object data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    /**
     * Menyisipkan elemen baru pada indeks tertentu.
     *
     * @param index posisi penyisipan (berbasis 0)
     * @param data  data yang akan disisipkan
     */
    @Override
    public void insertIndex(int index, Object data) {
        if (index < 0) {
            System.out.println("Indeks tidak boleh negatif!");
            return;
        }
        if (index == 0) {
            insertHead(data);
            return;
        }
        Node newNode = new Node(data);
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            if (current == null) {
                System.out.println("Indeks melebihi panjang list!");
                return;
            }
            current = current.next;
        }
        if (current == null) {
            System.out.println("Indeks melebihi panjang list!");
            return;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    /**
     * Menghapus simpul pertama (head) dari list.
     */
    @Override
    public void deleteHead() {
        if (head == null) {
            System.out.println("List kosong, tidak ada yang bisa dihapus.");
            return;
        }
        head = head.next;
    }

    /**
     * Menghapus simpul terakhir (tail) dari list.
     */
    @Override
    public void deleteTail() {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    /**
     * Menghapus simpul pada indeks tertentu.
     *
     * @param index posisi simpul yang akan dihapus (berbasis 0)
     */
    @Override
    public void deleteIndex(int index) {
        if (head == null || index < 0) {
            System.out.println("Operasi tidak valid!");
            return;
        }
        if (index == 0) {
            deleteHead();
            return;
        }
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            if (current == null || current.next == null) {
                System.out.println("Indeks di luar jangkauan!");
                return;
            }
            current = current.next;
        }
        if (current.next == null) {
            System.out.println("Indeks di luar jangkauan!");
            return;
        }
        current.next = current.next.next;
    }

    /**
     * Mencari indeks pertama dari simpul yang memiliki data sama dengan {@code key}.
     * Aman terhadap nilai {@code null}.
     *
     * @param key nilai kunci yang dicari
     * @return indeks elemen jika ditemukan, atau {@code -1} jika tidak ditemukan
     */
    @Override
    public int search(Object key) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (key == null ? current.data == null : (current.data != null && current.data.equals(key))) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    /**
     * Menampilkan seluruh elemen dalam list dengan format {@code a -> b -> null}.
     */
    @Override
    public void display() {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
