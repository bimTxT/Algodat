package tree;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi struktur data Binary Search Tree (BST) untuk nilai integer
 * menggunakan {@link BinaryNode}.
 * <p>Nilai duplikat diabaikan saat penyisipan.</p>
 */
public class BinarySearchTree {
    private BinaryNode root;

    /**
     * Membuat {@code BinarySearchTree} baru dalam keadaan kosong.
     */
    public BinarySearchTree() {
        this.root = null;
    }

    /**
     * Mengambil simpul akar (root) BST.
     *
     * @return simpul root, atau {@code null} jika BST kosong
     */
    public BinaryNode getRoot() {
        return this.root;
    }

    /**
     * Memeriksa apakah BST dalam keadaan kosong.
     *
     * @return {@code true} jika kosong, {@code false} jika ada elemen
     */
    public boolean isEmpty() {
        return this.root == null;
    }

    /**
     * Menyisipkan nilai integer baru ke dalam BST sesuai aturan urutan BST.
     * Nilai yang sudah ada (duplikat) tidak ditambahkan ulang.
     *
     * @param value nilai integer yang akan disisipkan
     */
    public void insert(int value) {
        this.root = insertRecursive(this.root, value);
    }

    private BinaryNode insertRecursive(BinaryNode node, int value) {
        if (node == null) {
            return new BinaryNode(value);
        }
        int current = (int) node.getElem();
        if (value < current) {
            node.setLeft(insertRecursive(node.getLeft(), value));
        } else if (value > current) {
            node.setRight(insertRecursive(node.getRight(), value));
        }
        return node;
    }

    /**
     * Mencari apakah nilai integer tertentu tersimpan di dalam BST.
     *
     * @param value nilai integer yang dicari
     * @return {@code true} jika ditemukan, {@code false} jika tidak ditemukan
     */
    public boolean search(int value) {
        BinaryNode current = this.root;
        while (current != null) {
            int val = (int) current.getElem();
            if (value == val) {
                return true;
            } else if (value < val) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return false;
    }

    /**
     * Menghapus nilai integer tertentu dari BST jika ditemukan.
     * Menangani kasus simpul daun, satu anak, maupun dua anak (menggunakan in-order successor).
     *
     * @param value nilai integer yang akan dihapus
     */
    public void delete(int value) {
        this.root = deleteRecursive(this.root, value);
    }

    private BinaryNode deleteRecursive(BinaryNode node, int value) {
        if (node == null) {
            return null;
        }
        int current = (int) node.getElem();
        if (value < current) {
            node.setLeft(deleteRecursive(node.getLeft(), value));
        } else if (value > current) {
            node.setRight(deleteRecursive(node.getRight(), value));
        } else {
            if (node.getLeft() == null) {
                return node.getRight();
            }
            if (node.getRight() == null) {
                return node.getLeft();
            }
            int successorVal = findMin(node.getRight());
            node.setElem(successorVal);
            node.setRight(deleteRecursive(node.getRight(), successorVal));
        }
        return node;
    }

    private int findMin(BinaryNode node) {
        BinaryNode current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return (int) current.getElem();
    }

    /**
     * Mengembalikan daftar seluruh nilai integer dalam BST dalam urutan terurut menaik (In-Order).
     *
     * @return {@link List} berisi elemen hasil traversal In-Order
     */
    public List<Integer> inOrderList() {
        List<Integer> result = new ArrayList<>();
        collectInOrder(this.root, result);
        return result;
    }

    private void collectInOrder(BinaryNode node, List<Integer> result) {
        if (node != null) {
            collectInOrder(node.getLeft(), result);
            result.add((int) node.getElem());
            collectInOrder(node.getRight(), result);
        }
    }

    /**
     * Mencetak seluruh elemen BST dalam urutan menaik (In-Order) ke keluaran standar.
     */
    public void displayInOrder() {
        List<Integer> list = inOrderList();
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
}
