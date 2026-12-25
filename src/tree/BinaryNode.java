package tree;

/**
 * Representasi satu simpul (node) pada struktur data pohon biner (Binary Tree / BST).
 */
public class BinaryNode {
    private Object element;
    private BinaryNode left;
    private BinaryNode right;

    /**
     * Membuat simpul biner baru dengan elemen tertentu tanpa anak kiri maupun kanan.
     *
     * @param element data yang disimpan pada simpul
     */
    public BinaryNode(Object element) {
        this.element = element;
        this.left = null;
        this.right = null;
    }

    /**
     * Mengambil elemen data pada simpul ini.
     *
     * @return objek data simpul
     */
    public Object getElem() {
        return this.element;
    }

    /**
     * Mengubah elemen data pada simpul ini.
     *
     * @param element objek data baru
     */
    public void setElem(Object element) {
        this.element = element;
    }

    /**
     * Mengambil simpul anak kiri.
     *
     * @return simpul kiri, atau {@code null} jika tidak ada
     */
    public BinaryNode getLeft() {
        return this.left;
    }

    /**
     * Menetapkan simpul anak kiri.
     *
     * @param left simpul kiri baru
     */
    public void setLeft(BinaryNode left) {
        this.left = left;
    }

    /**
     * Mengambil simpul anak kanan.
     *
     * @return simpul kanan, atau {@code null} jika tidak ada
     */
    public BinaryNode getRight() {
        return this.right;
    }

    /**
     * Menetapkan simpul anak kanan.
     *
     * @param right simpul kanan baru
     */
    public void setRight(BinaryNode right) {
        this.right = right;
    }
}
