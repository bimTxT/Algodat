# Dokumentasi API — `algodat-lib`

Referensi API lengkap untuk seluruh 7 package (28 file sumber) dalam pustaka Java **Algodat Library (`algodat-lib.jar`)**. Dokumentasi HTML otomatis hasil generator `javadoc` tersedia di [`docs/javadoc/index.html`](javadoc/index.html).

## Daftar Package

1. [`linkedlist`](#1-package-linkedlist) — `AbstractList`, `Entity`, `Node`, `SinglyLinkedList`
2. [`stack`](#2-package-stack) — `StackADT`, `Stack`, `CheckingParenthesis`, `InfixToPostfix`, `EvaluatingPostfix`
3. [`queue`](#3-package-queue) — `QueueADT<T>`, `QueueNode<T>`, `MyQueue<T>`
4. [`sorting`](#4-package-sorting) — `Sorter`, `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort`
5. [`searching`](#5-package-searching) — `Searcher`, `LinearSearch`, `BinarySearch`
6. [`tree`](#6-package-tree) — `BinaryNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree`
7. [`graph`](#7-package-graph) — `Edge`, `GraphADT`, `Graph`

---

## 1. Package `linkedlist`

Menyediakan struktur data Singly Linked List dengan pembungkus data `Entity` yang aman terhadap `null`.

### `AbstractList` (`abstract class`)

Kelas abstrak dasar yang mendefinisikan kontrak operasi untuk struktur data list linear.

- **Field:** `public Node head` — simpul pertama (kepala) list.
- **Konstruktor:** `protected AbstractList()` — konstruktor default bagi kelas turunan.
- **Method Abstrak:**

| Signature | Parameter | Return | Keterangan |
|---|---|---|---|
| `insertHead(Object data)` | `data`: objek data | `void` | Menyisipkan elemen di awal list |
| `insertTail(Object data)` | `data`: objek data | `void` | Menyisipkan elemen di akhir list |
| `insertIndex(int index, Object data)` | `index`: posisi 0-based, `data`: objek | `void` | Menyisipkan elemen pada indeks tertentu |
| `deleteHead()` | — | `void` | Menghapus elemen pertama list |
| `deleteTail()` | — | `void` | Menghapus elemen terakhir list |
| `deleteIndex(int index)` | `index`: posisi 0-based | `void` | Menghapus elemen pada indeks tertentu |
| `search(Object key)` | `key`: nilai kunci | `int` | Indeks elemen jika ditemukan, atau `-1` |
| `display()` | — | `void` | Menampilkan isi list ke `System.out` |

### `Entity` (`class`)

Pembungkus objek bebas untuk disimpan di dalam `Node`. Mengimplementasikan `equals(Object)` dan `hashCode()` berbasis `Objects.equals` sehingga aman terhadap nilai `null` dan dapat dibandingkan baik dengan sesama `Entity` maupun nilai mentahnya (misalnya `Integer`).

- **Field:** `public Object bebas`
- **Konstruktor:** `public Entity(Object bebas)`
- **Method Utama:** `equals(Object obj) : boolean`, `hashCode() : int`, `toString() : String`.
- **Kompleksitas:** Waktu $O(1)$, Ruang $O(1)$.

### `Node` (`class`)

Representasi satu simpul pada Singly Linked List.

- **Field:** `public Object data`, `public Node next`
- **Konstruktor:** `public Node()`, `public Node(Object data)`
- **Method Utama:** `getElemen() : Object`, `setElemen(Object data) : void`, `getNext() : Node`, `setNext(Node next) : void`.
- **Kompleksitas:** Waktu $O(1)$, Ruang $O(1)$.

### `SinglyLinkedList` (`extends AbstractList`)

Implementasi Singly Linked List dinamis tanpa pointer `tail`.

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `SinglyLinkedList()` | — | — | $O(1)$ | $O(1)$ | Membuat list kosong |
| `getHead()` | — | `Node` | $O(1)$ | $O(1)$ | Mengambil simpul head |
| `setHead(Node head)` | `head`: simpul baru | `void` | $O(1)$ | $O(1)$ | Mengganti simpul head |
| `kosong()` | — | `boolean` | $O(1)$ | $O(1)$ | `true` jika `head == null` |
| `ukuran()` | — | `int` | $O(n)$ | $O(1)$ | Menghitung jumlah simpul |
| `add(Node newNode)` | `newNode`: simpul baru | `void` | $O(n)$ | $O(1)$ | Menambah simpul di akhir (aman `null`) |
| `get(int index)` | `index`: posisi 0-based | `Object` | $O(n)$ | $O(1)$ | Data di indeks atau `null` jika invalid |
| `toArray()` | — | `int[]` | $O(n)$ | $O(n)$ | Konversi isi integer/Entity ke `int[]` |
| `fromArray(int[] arr)` | `arr`: array sumber | `void` | $O(n^2)$ | $O(n)$ | Mengisi ulang list (aman `null`) |
| `insertHead(Object data)` | `data`: elemen | `void` | $O(1)$ | $O(1)$ | Sisip di awal |
| `insertTail(Object data)` | `data`: elemen | `void` | $O(n)$ | $O(1)$ | Sisip di akhir |
| `insertIndex(int index, Object data)` | `index`, `data` | `void` | $O(n)$ | $O(1)$ | Sisip di indeks tertentu (cek negatif/bounds) |
| `deleteHead()` | — | `void` | $O(1)$ | $O(1)$ | Hapus elemen pertama |
| `deleteTail()` | — | `void` | $O(n)$ | $O(1)$ | Hapus elemen terakhir |
| `deleteIndex(int index)` | `index`: posisi 0-based | `void` | $O(n)$ | $O(1)$ | Hapus elemen pada indeks |
| `search(Object key)` | `key`: kunci | `int` | $O(n)$ | $O(1)$ | Indeks pertama yang cocok atau `-1` |
| `display()` | — | `void` | $O(n)$ | $O(1)$ | Cetak `a -> b -> null` |

```java
import linkedlist.Entity;
import linkedlist.SinglyLinkedList;

SinglyLinkedList list = new SinglyLinkedList();
list.insertTail(new Entity(10));
list.insertHead(new Entity(5));
list.insertIndex(1, new Entity(7));
System.out.println(list.get(1));      // 7
System.out.println(list.search(10));  // 2
list.display();                       // 5 -> 7 -> 10 -> null
```

---

## 2. Package `stack`

Menyediakan ADT Stack (LIFO) berbasis linked node serta tiga utilitas klasik pemrosesan ekspresi.

### `StackADT` (`interface`)

Kontrak operasi LIFO: `push(Object item)`, `pop()`, `top()`, `isEmpty()`, `size()`.

### `Stack` (`implements StackADT`)

Implementasi Stack berbasis simpul internal privat `ListNode` dengan penghitung `count` agar `size()` berjalan dalam waktu konstan.

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `Stack()` | — | — | $O(1)$ | $O(1)$ | Membuat stack kosong |
| `push(Object item)` | `item`: objek | `void` | $O(1)$ | $O(1)$ | Menaruh elemen di puncak |
| `pop()` | — | `Object` | $O(1)$ | $O(1)$ | Menghapus & mengembalikan puncak, atau `null` |
| `top()` | — | `Object` | $O(1)$ | $O(1)$ | Melihat puncak tanpa menghapus, atau `null` |
| `isEmpty()` | — | `boolean` | $O(1)$ | $O(1)$ | `true` jika stack kosong |
| `size()` | — | `int` | $O(1)$ | $O(1)$ | Jumlah elemen saat ini |

### `CheckingParenthesis` (`class` utilitas)

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `public static boolean checkParenthesis(String exp)` | `exp`: ekspresi | `boolean` | $O(n)$ | $O(n)$ | Validasi keseimbangan `()`, `{}`, `[]`; `null` mengembalikan `false` |

### `InfixToPostfix` (`class` utilitas)

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `public static int priority(char op)` | `op`: operator | `int` | $O(1)$ | $O(1)$ | Prioritas `+-` (1), `*/` (2), `^` (3) |
| `public static String convert(String exp)` | `exp`: infix | `String` | $O(n)$ | $O(n)$ | Konversi infix ke postfix (huruf & angka, `^` right-associative) |

### `EvaluatingPostfix` (`class` utilitas)

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `public static double calculate(String exp)` | `exp`: postfix | `double` | $O(n)$ | $O(n)$ | Evaluasi postfix digit tunggal (`+ - * / ^`). Melempar `IllegalArgumentException` jika ekspresi tidak valid, `ArithmeticException` jika bagi nol |

```java
import stack.CheckingParenthesis;
import stack.EvaluatingPostfix;
import stack.InfixToPostfix;
import stack.Stack;

Stack s = new Stack();
s.push("A");
System.out.println(s.pop());                              // A
System.out.println(CheckingParenthesis.checkParenthesis("{[()]}")); // true
System.out.println(InfixToPostfix.convert("A+B*(C-D)"));  // ABCD-*+
System.out.println(EvaluatingPostfix.calculate("23*54*+9-")); // 17.0
```

---

## 3. Package `queue`

Menyediakan ADT Queue (FIFO) generik yang juga digunakan ulang oleh `tree.BinaryTree` dan `graph.Graph`.

### `QueueADT<T>` (`interface`)

Kontrak generik FIFO: `enqueue(T item)`, `dequeue()`, `peek()`, `isEmpty()`, `size()`.

### `QueueNode<T>` (`class`)

Simpul generik internal/publik untuk `MyQueue<T>`.

- **Konstruktor:** `public QueueNode(T data)`
- **Method Utama:** `getData() : T`, `setData(T data) : void`, `getNext() : QueueNode<T>`, `setNext(QueueNode<T> next) : void`.
- **Kompleksitas:** Waktu $O(1)$, Ruang $O(1)$.

### `MyQueue<T>` (`implements QueueADT<T>`)

Implementasi Queue generik berbasis pointer `head` dan `tail` beserta alias kompatibilitas versi lama.

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `MyQueue()` | — | — | $O(1)$ | $O(1)$ | Membuat queue kosong |
| `enqueue(T item)` | `item`: elemen | `void` | $O(1)$ | $O(1)$ | Tambah elemen ke belakang |
| `dequeue()` | — | `T` | $O(1)$ | $O(1)$ | Hapus & kembalikan elemen depan, atau `null` |
| `peek()` | — | `T` | $O(1)$ | $O(1)$ | Lihat elemen depan tanpa hapus, atau `null` |
| `isEmpty()` | — | `boolean` | $O(1)$ | $O(1)$ | `true` jika kosong |
| `size()` | — | `int` | $O(1)$ | $O(1)$ | Jumlah elemen saat ini |
| `addData(T x)` | `x`: elemen | `void` | $O(1)$ | $O(1)$ | Alias `enqueue(x)` |
| `removeData()` | — | `T` | $O(1)$ | $O(1)$ | Alias `dequeue()` |
| `getFront()` | — | `T` | $O(1)$ | $O(1)$ | Alias `peek()` |
| `checkEmpty()` | — | `boolean` | $O(1)$ | $O(1)$ | Alias `isEmpty()` |
| `printQueue()` | — | `void` | $O(n)$ | $O(1)$ | Cetak isi antrean ke `System.out` |

```java
import queue.MyQueue;

MyQueue<String> queue = new MyQueue<>();
queue.enqueue("Pertama");
queue.addData("Kedua");
System.out.println(queue.peek());     // Pertama
System.out.println(queue.dequeue());  // Pertama
System.out.println(queue.size());     // 1
```

---

## 4. Package `sorting`

Seluruh algoritma pengurutan mengimplementasikan `Sorter`, bekerja pada `SinglyLinkedList`, aman terhadap list `null`/kosong/1 elemen, serta menyediakan flag `verbose` (default `false`).

### `Sorter` (`interface`)

- `void sort()` — mengurutkan data secara menaik (*ascending*).

### Ringkasan Kelas Pengurutan

Setiap kelas memiliki dua konstruktor:
- `public XxxSort(SinglyLinkedList list)` (default `verbose = false`)
- `public XxxSort(SinglyLinkedList list, boolean verbose)`

| Kelas | Method Utama & Alias | Waktu (Best / Avg / Worst) | Ruang | Catatan Implementasi |
|---|---|---|---|---|
| `BubbleSort` | `sort()`, `bubbleSort()`, `cetak()` | $O(n)$ / $O(n^2)$ / $O(n^2)$ | $O(1)$ | Tukar elemen bersebelahan dengan early-exit flag `swapped` |
| `SelectionSort` | `sort()`, `selectionSort()`, `cetak()` | $O(n^2)$ / $O(n^2)$ / $O(n^2)$ | $O(1)$ | Mencari node terkecil lalu menukar elemennya |
| `InsertionSort` | `sort()`, `insertionSort() : SinglyLinkedList`, `setList(...)`, `cetak(...)` | $O(n^2)$ / $O(n^2)$ / $O(n^2)$* | $O(n)$ | Membangun list terurut baru dan memperbarui `head` list asal |
| `ShellSort` | `sort()`, `shellSort()` | $O(n \log n)$ / $O(n^{1.5})$ / $O(n^2)$ | $O(n)$ | Murni Gapped Insertion Sort dengan `gap = n/2 .. 1` |
| `MergeSort` | `sort()`, `mergeSort(int[], int, int)`, `merge(int[], int, int, int)` | $O(n \log n)$ / $O(n \log n)$ / $O(n \log n)$ | $O(n)$ | Divide and Conquer stabil berbasis array sementara |
| `QuickSort` | `sort()`, `quickSort(int[], int, int)`, `partition(int[], int, int)` | $O(n \log n)$ / $O(n \log n)$ / $O(n^2)$ | $O(\log n)$–$O(n)$ | Partisi Lomuto (pivot = elemen terakhir) |

*\*Pada implementasi `InsertionSort` yang menyisipkan dari depan ke list baru terurut (`insertToNewList`), setiap penyisipan elemen yang sudah terurut menaik tetap menelusuri sampai ekor list sementara.*

> **Catatan Overhead Konversi:** `ShellSort`, `MergeSort`, dan `QuickSort` memakai `toArray()`/`fromArray()` sehingga pada list besar terdapat tambahan biaya rekonstruksi `fromArray()` sebesar $O(n^2)$ akibat `insertTail()` tanpa pointer `tail`.

```java
import linkedlist.SinglyLinkedList;
import sorting.MergeSort;
import sorting.Sorter;

SinglyLinkedList list = new SinglyLinkedList();
list.fromArray(new int[]{9, 3, 7, 1, 5});
Sorter sorter = new MergeSort(list); // verbose = false
sorter.sort();
list.display(); // 1 -> 3 -> 5 -> 7 -> 9 -> null
```

---

## 5. Package `searching`

### `Searcher` (`interface`)

- `int search(int[] data, int target)`
- `int search(SinglyLinkedList list, int target)`

### `LinearSearch` (`implements Searcher`)

Pencarian berurutan; **tidak** mensyaratkan data terurut. Aman terhadap `null`/kosong.

| Signature | Waktu (Best / Avg / Worst) | Ruang | Keterangan |
|---|---|---|---|
| `LinearSearch()` | $O(1)$ | $O(1)$ | Konstruktor default |
| `search(int[] data, int target)` | $O(1)$ / $O(n)$ / $O(n)$ | $O(1)$ | Mengembalikan indeks pertama atau `-1` |
| `search(SinglyLinkedList list, int target)` | $O(1)$ / $O(n)$ / $O(n)$ | $O(1)$ | Traversal langsung node per node (tanpa salin array) |

### `BinarySearch` (`implements Searcher`)

Pencarian biner; **prasyarat:** data terurut menaik (*ascending*). Menggunakan rumus titik tengah aman overflow `low + (high - low) / 2`.

| Signature | Waktu (Best / Avg / Worst) | Ruang | Keterangan |
|---|---|---|---|
| `BinarySearch()` | $O(1)$ | $O(1)$ | Konstruktor default |
| `search(int[] data, int target)` | $O(1)$ / $O(\log n)$ / $O(\log n)$ | $O(1)$ | Versi iteratif pada array |
| `search(SinglyLinkedList list, int target)` | $O(n)$ (konversi) + $O(\log n)$ | $O(n)$ | Konversi via `toArray()` lalu binary search |
| `searchRecursive(int[] data, int target)` | $O(1)$ / $O(\log n)$ / $O(\log n)$ | $O(\log n)$ | Wrapper rekursif |
| `searchRecursive(int[] data, int target, int low, int high)` | $O(1)$ / $O(\log n)$ / $O(\log n)$ | $O(\log n)$ | Pencarian rekursif pada rentang `[low, high]` |

```java
import searching.BinarySearch;
import searching.LinearSearch;

int[] sorted = {2, 5, 8, 12, 16, 23, 38};
LinearSearch ls = new LinearSearch();
BinarySearch bs = new BinarySearch();
System.out.println(ls.search(sorted, 16));           // 4
System.out.println(bs.search(sorted, 16));           // 4
System.out.println(bs.searchRecursive(sorted, 23));  // 5
```

---

## 6. Package `tree`

### `BinaryNode` (`class`)

Simpul dasar pohon biner dengan data bertipe `Object`, anak kiri (`left`), dan anak kanan (`right`).

- **Konstruktor:** `public BinaryNode(Object element)`
- **Method Utama:** `getElem()`, `setElem(Object)`, `getLeft()`, `setLeft(BinaryNode)`, `getRight()`, `setRight(BinaryNode)`.
- **Kompleksitas:** Waktu $O(1)$, Ruang $O(1)$.

### `BinaryTree` (`class`)

Menggabungkan empat traversal pohon biner dalam satu kelas fleksibel. `levelOrder` memanfaatkan `queue.MyQueue<BinaryNode>`.

| Signature | Waktu | Ruang | Keterangan |
|---|---|---|---|
| `BinaryTree()` / `BinaryTree(BinaryNode root)` | $O(1)$ | $O(1)$ | Pohon kosong atau dengan root kustom |
| `getRoot()` / `setRoot(BinaryNode root)` | $O(1)$ | $O(1)$ | Getter/setter simpul akar |
| `buildAlphabetTree() : BinaryNode` | $O(1)$ (26 simpul) | $O(1)$ | Membangun complete binary tree huruf `A`–`Z` |
| `preOrder()` / `preOrder(BinaryNode)` | $O(n)$ | $O(h)$ | Traversal Root → Left → Right |
| `inOrder()` / `inOrder(BinaryNode)` | $O(n)$ | $O(h)$ | Traversal Left → Root → Right |
| `postOrder()` / `postOrder(BinaryNode)` | $O(n)$ | $O(h)$ | Traversal Left → Right → Root |
| `levelOrder()` / `levelOrder(BinaryNode)` | $O(n)$ | $O(w)$ | Traversal BFS memakai `queue.MyQueue` ($w$ = lebar maksimum) |

### `BinarySearchTree` (`class`)

Implementasi Binary Search Tree untuk bilangan bulat (`int`) menggunakan `BinaryNode`. Nilai duplikat diabaikan saat `insert`.

| Signature | Waktu (Avg / Worst) | Ruang | Keterangan |
|---|---|---|---|
| `BinarySearchTree()` | $O(1)$ | $O(1)$ | Membuat BST kosong |
| `getRoot() : BinaryNode` | $O(1)$ | $O(1)$ | Mengambil simpul akar |
| `isEmpty() : boolean` | $O(1)$ | $O(1)$ | `true` jika kosong |
| `insert(int value)` | $O(\log n)$ / $O(n)$ | $O(h)$ | Sisip rekursif sesuai sifat BST |
| `search(int value) : boolean` | $O(\log n)$ / $O(n)$ | $O(1)$ | Pencarian iteratif |
| `delete(int value)` | $O(\log n)$ / $O(n)$ | $O(h)$ | Hapus leaf, 1 anak, atau 2 anak (*in-order successor*) |
| `inOrderList() : List<Integer>` | $O(n)$ | $O(n)$ | Daftar terurut menaik |
| `displayInOrder()` | $O(n)$ | $O(n)$ | Cetak isi In-Order ke `System.out` |

### `HeapTree` (`class`)

Implementasi Max-Heap berbasis array `int[]` berkapasitas tetap dengan validasi kapasitas.

| Signature | Waktu | Ruang | Keterangan |
|---|---|---|---|
| `HeapTree(int kapasitas)` | $O(1)$ | $O(k)$ | Melempar `IllegalArgumentException` jika `kapasitas <= 0` |
| `insert(int nilai)` | $O(\log n)$ | $O(1)$ | Diabaikan jika `isFull()` |
| `extractMax() : int` | $O(\log n)$ | $O(1)$ | Menghapus & mengembalikan maksimum, atau `-1` jika kosong |
| `peekMax() : int` | $O(1)$ | $O(1)$ | Nilai maksimum tanpa hapus, atau `-1` jika kosong |
| `getUkuran()` / `size() : int` | $O(1)$ | $O(1)$ | Jumlah elemen aktif |
| `getKapasitas() : int` | $O(1)$ | $O(1)$ | Kapasitas maksimum |
| `isEmpty()` / `isFull() : boolean` | $O(1)$ | $O(1)$ | Pemeriksaan status kapasitas |
| `getElement(int index) : int` | $O(1)$ | $O(1)$ | Akses array internal (cek bounds) |
| `toArray() : int[]` | $O(n)$ | $O(n)$ | Salinan elemen aktif |
| `preOrder(int)` / `inOrder(int)` / `postOrder(int)` | $O(n)$ | $O(\log n)$ | Traversal rekursif dari indeks |
| `levelOrder()` | $O(n)$ | $O(1)$ | Cetak urutan array internal |

```java
import tree.BinarySearchTree;
import tree.BinaryTree;
import tree.HeapTree;

BinaryTree bt = new BinaryTree();
bt.buildAlphabetTree();
bt.levelOrder(); // A B C D ... Z

BinarySearchTree bst = new BinarySearchTree();
bst.insert(50); bst.insert(30); bst.insert(70);
bst.delete(50);
System.out.println(bst.inOrderList()); // [30, 70]

HeapTree heap = new HeapTree(10);
heap.insert(20); heap.insert(50); heap.insert(30);
System.out.println(heap.extractMax()); // 50
```

---

## 7. Package `graph`

### `Edge` (`class implements Comparable<Edge>`)

Representasi sisi berbobot untuk `Graph`. Mengurutkan berdasarkan `weight` secara menaik.

- **Field:** `public final int src`, `public final int dest`, `public final int weight`
- **Konstruktor:** `Edge(int src, int dest)` (default `weight = 1`), `Edge(int src, int dest, int weight)`
- **Method Utama:** `getSrc()`, `getDest()`, `getWeight()`, `compareTo(Edge)`, `equals(Object)`, `hashCode()`, `toString()`.
- **Kompleksitas:** Waktu $O(1)$, Ruang $O(1)$.

### `GraphADT` (`interface`)

Kontrak operasi graph berbobot/tak-berbobot: `addEdge(int, int)`, `addEdge(int, int, int)`, `getVertices()`, `isDirected()`, `bfs(int)`, `dfs(int)`, `dijkstra(int)`, `primMST()`, `kruskalMST()`, `display()`.

### `Graph` (`implements GraphADT`)

Implementasi Graph menggunakan **Adjacency List** berbasis `List<List<Edge>>`. Mendukung graph berarah (*directed*) maupun tak berarah (*undirected*), berbobot maupun tak berbobot (default bobot `1`).

| Signature | Parameter | Return | Waktu | Ruang | Keterangan |
|---|---|---|---|---|---|
| `Graph(int vertices)` | `vertices`: jumlah simpul | — | $O(V)$ | $O(V)$ | Membuat undirected graph |
| `Graph(int vertices, boolean directed)` | `vertices`, `directed` | — | $O(V)$ | $O(V)$ | Validasi `vertices >= 0` |
| `addEdge(int src, int dest)` | simpul sumber & tujuan | `void` | $O(1)$ amortized | $O(1)$ | Bobot default `1` |
| `addEdge(int src, int dest, int weight)` | `src`, `dest`, `weight` | `void` | $O(1)$ amortized | $O(1)$ | Menambah sisi berbobot (2 arah jika undirected) |
| `getVertices()` / `isDirected()` | — | `int` / `boolean` | $O(1)$ | $O(1)$ | Metadata graph |
| `getNeighbors(int vertex)` | `vertex`: indeks | `List<Integer>` | $O(\deg)$ | $O(\deg)$ | Unmodifiable list indeks tetangga |
| `getEdges(int vertex)` / `getAllEdges()` | `vertex` / — | `List<Edge>` | $O(1)$ | $O(1)$ | Unmodifiable list sisi keluar / seluruh sisi unik |
| `getTotalWeight(List<Edge> edges)` | `edges`: daftar sisi | `int` | $O(E)$ | $O(1)$ | Static helper penjumlahan bobot MST/subgraf |
| `bfs(int startVertex)` / `bfs(int, boolean print)` | `startVertex`, opsi cetak | `List<Integer>` | $O(V + E)$ | $O(V)$ | Breadth-First Search menggunakan `queue.MyQueue<Integer>` |
| `dfs(int startVertex)` / `dfs(int, boolean print)` | `startVertex`, opsi cetak | `List<Integer>` | $O(V + E)$ | $O(V)$ | Depth-First Search iteratif menggunakan `stack.Stack` |
| `dijkstra(int startVertex)` / `dijkstra(int, boolean)` / `printDijkstra(int)` | `startVertex`, opsi cetak | `int[]` | $O((V + E) \log V)$ | $O(V + E)$ | Shortest Path (bobot non-negatif; `Integer.MAX_VALUE` bila tak terjangkau) |
| `primMST()` / `primMST(boolean print)` | opsi cetak | `List<Edge>` | $O((V + E) \log V)$ | $O(V + E)$ | Minimum Spanning Tree (khusus undirected graph) |
| `kruskalMST()` / `kruskalMST(boolean print)` | opsi cetak | `List<Edge>` | $O(E \log E)$ | $O(V + E)$ | Minimum Spanning Tree via Union-Find (khusus undirected) |
| `display()` | — | `void` | $O(V + E)$ | $O(1)$ | Cetak adjacency list beserta bobot |

```java
import graph.Edge;
import graph.Graph;
import java.util.Arrays;
import java.util.List;

Graph g = new Graph(6, false); // undirected weighted
g.addEdge(0, 1, 4);
g.addEdge(0, 2, 2);
g.addEdge(1, 2, 1);
g.addEdge(1, 3, 5);
g.addEdge(3, 4, 2);
g.addEdge(4, 5, 3);

System.out.println(g.bfs(0));                        // [0, 1, 2, 3, 4, 5]
System.out.println(g.dfs(0));                        // [0, 1, 2, 3, 4, 5]
System.out.println(Arrays.toString(g.dijkstra(0)));  // [0, 3, 2, 8, 10, 13]

List<Edge> prim = g.primMST(true);
List<Edge> kruskal = g.kruskalMST(true);
System.out.println("Total bobot: " + Graph.getTotalWeight(prim)); // 13
```
