# Package `tree`

Implementasi struktur data pohon biner: `BinaryTree` (4 traversal), `BinarySearchTree` (BST integer), dan `HeapTree` (Max-Heap array).

## Daftar Kelas

| Kelas | Deskripsi |
|---|---|
| `BinaryNode` | Simpul dasar pohon biner (`element`, `left`, `right`) |
| `BinaryTree` | Gabungan traversal `preOrder`, `inOrder`, `postOrder`, dan `levelOrder` (via `queue.MyQueue`), plus `buildAlphabetTree()` |
| `BinarySearchTree` | BST integer dengan `insert`, `search`, `delete` (leaf/1-child/2-children), dan `inOrderList()` |
| `HeapTree` | Max-Heap berkapasitas tetap dengan `insert`, `extractMax`, `peekMax`, getter ukuran/kapasitas, dan 4 traversal |

## Kompleksitas Utama

| Kelas / Method | Average | Worst | Ruang |
|---|---|---|---|
| `BinaryTree`: semua traversal | $O(n)$ | $O(n)$ | $O(h)$ / $O(w)$ |
| `BinarySearchTree`: `insert`, `search`, `delete` | $O(\log n)$ | $O(n)$ | $O(h)$ |
| `BinarySearchTree`: `inOrderList()` | $O(n)$ | $O(n)$ | $O(n)$ |
| `HeapTree`: `insert`, `extractMax` | $O(\log n)$ | $O(\log n)$ | $O(k)$ |
| `HeapTree`: `peekMax`, `size`, `isEmpty`, `isFull` | $O(1)$ | $O(1)$ | $O(k)$ |

## Contoh Penggunaan

```java
import tree.BinarySearchTree;
import tree.BinaryTree;
import tree.HeapTree;

BinaryTree bt = new BinaryTree();
bt.buildAlphabetTree();
bt.levelOrder();

BinarySearchTree bst = new BinarySearchTree();
bst.insert(50); bst.insert(30); bst.insert(70);
System.out.println(bst.inOrderList()); // [30, 50, 70]

HeapTree heap = new HeapTree(5);
heap.insert(10); heap.insert(40); heap.insert(20);
System.out.println(heap.extractMax()); // 40
```
