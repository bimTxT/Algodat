package tree;

import queue.MyQueue;

/**
 * Representasi pohon biner umum yang menggabungkan traversal Pre-Order, In-Order,
 * Post-Order, dan Level-Order dalam satu class fleksibel.
 * Mendukung pohon kustom melalui {@link BinaryNode} maupun pohon demo alfabet A-Z.
 */
public class BinaryTree {
    private BinaryNode root;

    /**
     * Membuat pohon biner kosong.
     */
    public BinaryTree() {
        this.root = null;
    }

    /**
     * Membuat pohon biner dengan simpul akar (root) kustom.
     *
     * @param root simpul akar pohon
     */
    public BinaryTree(BinaryNode root) {
        this.root = root;
    }

    /**
     * Mengambil simpul akar pohon.
     *
     * @return simpul akar, atau {@code null} jika pohon kosong
     */
    public BinaryNode getRoot() {
        return this.root;
    }

    /**
     * Menetapkan simpul akar pohon.
     *
     * @param root simpul akar baru
     */
    public void setRoot(BinaryNode root) {
        this.root = root;
    }

    /**
     * Membangun pohon biner lengkap berisi huruf alfabet {@code A} hingga {@code Z}
     * untuk keperluan demonstrasi, menyetelnya sebagai {@code root}, dan mengembalikannya.
     *
     * @return simpul akar ({@code 'A'}) dari pohon alfabet yang baru dibangun
     */
    public BinaryNode buildAlphabetTree() {
        BinaryNode[] daftar = new BinaryNode[26];
        for (int i = 0; i < 26; i++) {
            char huruf = (char) ('A' + i);
            daftar[i] = new BinaryNode(huruf);
        }
        for (int i = 0; i < 26; i++) {
            int kiri = 2 * i + 1;
            int kanan = 2 * i + 2;
            if (kiri < 26) {
                daftar[i].setLeft(daftar[kiri]);
            }
            if (kanan < 26) {
                daftar[i].setRight(daftar[kanan]);
            }
        }
        this.root = daftar[0];
        return this.root;
    }

    /**
     * Melakukan traversal Pre-Order mulai dari {@code root} dan mencetak hasilnya dalam satu baris.
     */
    public void preOrder() {
        preOrder(this.root);
        System.out.println();
    }

    /**
     * Melakukan traversal Pre-Order (Root, Left, Right) mulai dari simpul tertentu.
     *
     * @param node simpul awal traversal
     */
    public void preOrder(BinaryNode node) {
        if (node != null) {
            System.out.print(node.getElem() + " ");
            preOrder(node.getLeft());
            preOrder(node.getRight());
        }
    }

    /**
     * Melakukan traversal In-Order mulai dari {@code root} dan mencetak hasilnya dalam satu baris.
     */
    public void inOrder() {
        inOrder(this.root);
        System.out.println();
    }

    /**
     * Melakukan traversal In-Order (Left, Root, Right) mulai dari simpul tertentu.
     *
     * @param node simpul awal traversal
     */
    public void inOrder(BinaryNode node) {
        if (node != null) {
            inOrder(node.getLeft());
            System.out.print(node.getElem() + " ");
            inOrder(node.getRight());
        }
    }

    /**
     * Melakukan traversal Post-Order mulai dari {@code root} dan mencetak hasilnya dalam satu baris.
     */
    public void postOrder() {
        postOrder(this.root);
        System.out.println();
    }

    /**
     * Melakukan traversal Post-Order (Left, Right, Root) mulai dari simpul tertentu.
     *
     * @param node simpul awal traversal
     */
    public void postOrder(BinaryNode node) {
        if (node != null) {
            postOrder(node.getLeft());
            postOrder(node.getRight());
            System.out.print(node.getElem() + " ");
        }
    }

    /**
     * Melakukan traversal Level-Order (BFS) mulai dari {@code root} menggunakan {@link MyQueue}.
     */
    public void levelOrder() {
        levelOrder(this.root);
        System.out.println();
    }

    /**
     * Melakukan traversal Level-Order (BFS) mulai dari simpul tertentu menggunakan {@link queue.MyQueue}.
     *
     * @param startNode simpul awal traversal
     */
    public void levelOrder(BinaryNode startNode) {
        if (startNode == null) {
            return;
        }
        MyQueue<BinaryNode> antrean = new MyQueue<>();
        antrean.enqueue(startNode);
        while (!antrean.isEmpty()) {
            BinaryNode bantu = antrean.dequeue();
            if (bantu != null) {
                System.out.print(bantu.getElem() + " ");
                if (bantu.getLeft() != null) {
                    antrean.enqueue(bantu.getLeft());
                }
                if (bantu.getRight() != null) {
                    antrean.enqueue(bantu.getRight());
                }
            }
        }
    }
}
