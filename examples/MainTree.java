import tree.BinarySearchTree;
import tree.BinaryTree;
import tree.HeapTree;

/**
 * Demo penggunaan package {@code tree}.
 */
public class MainTree {
    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO TREE ===");

        System.out.println("\n1. BinaryTree (Alfabet A-Z):");
        BinaryTree bt = new BinaryTree();
        bt.buildAlphabetTree();
        System.out.print("PreOrder   : ");
        bt.preOrder();
        System.out.print("InOrder    : ");
        bt.inOrder();
        System.out.print("PostOrder  : ");
        bt.postOrder();
        System.out.print("LevelOrder : ");
        bt.levelOrder();

        System.out.println("\n2. BinarySearchTree (BST Integer):");
        BinarySearchTree bst = new BinarySearchTree();
        int[] dataBst = {50, 30, 70, 20, 40, 60, 80};
        System.out.println("Insert data: 50, 30, 70, 20, 40, 60, 80");
        for (int v : dataBst) {
            bst.insert(v);
        }
        System.out.println("InOrder awal       : " + bst.inOrderList());
        System.out.println("Search(40) / (99)  : " + bst.search(40) + " / " + bst.search(99));
        bst.delete(20);
        bst.delete(50);
        System.out.println("Setelah hapus 20,50: " + bst.inOrderList());

        System.out.println("\n3. HeapTree (Max-Heap):");
        HeapTree heap = new HeapTree(10);
        int[] dataHeap = {15, 40, 30, 50, 20, 35};
        System.out.println("Insert data: 15, 40, 30, 50, 20, 35");
        for (int v : dataHeap) {
            heap.insert(v);
        }
        System.out.print("Heap LevelOrder    : ");
        heap.levelOrder();
        System.out.println();
        System.out.println("PeekMax            : " + heap.peekMax() + " (ukuran=" + heap.size() + ")");
        System.out.print("ExtractMax berurut : ");
        while (!heap.isEmpty()) {
            System.out.print(heap.extractMax() + " ");
        }
        System.out.println();
    }
}
